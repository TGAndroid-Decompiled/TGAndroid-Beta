package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
public final class oed {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final xfd b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final fgd i;
    public tha m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final bgd k = new IBinder.DeathRecipient() {
        @Override
        public final void binderDied() {
            oed oedVar = oed.this;
            int i = 0;
            oedVar.b.b("reportBinderDeath", new Object[0]);
            if (oedVar.j.get() == null) {
                oedVar.b.b("%s : Binder has died.", oedVar.c);
                ArrayList arrayList = oedVar.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((zfd) obj).a(new RemoteException(String.valueOf(oedVar.c).concat(" : Binder has died.")));
                }
                oedVar.d.clear();
                synchronized (oedVar.f) {
                    oedVar.e();
                }
                return;
            }
            gfc.e();
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    public oed(Context context, xfd xfdVar, String str, Intent intent, fgd fgdVar) {
        this.a = context;
        this.b = xfdVar;
        this.c = str;
        this.h = intent;
        this.i = fgdVar;
    }

    public static void b(oed oedVar, zfd zfdVar) {
        IInterface iInterface = oedVar.n;
        xfd xfdVar = oedVar.b;
        ArrayList arrayList = oedVar.d;
        int i = 0;
        if (iInterface == null && !oedVar.g) {
            xfdVar.b("Initiate binding to the service.", new Object[0]);
            arrayList.add(zfdVar);
            tha thaVar = new tha(oedVar, (byte) 1);
            oedVar.m = thaVar;
            oedVar.g = true;
            if (!oedVar.a.bindService(oedVar.h, thaVar, 1)) {
                xfdVar.b("Failed to bind to the service.", new Object[0]);
                oedVar.g = false;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((zfd) obj).a(new RuntimeException("Failed to bind to the service."));
                }
                arrayList.clear();
            }
        } else if (oedVar.g) {
            xfdVar.b("Waiting to bind to the service.", new Object[0]);
            arrayList.add(zfdVar);
        } else {
            zfdVar.run();
        }
    }

    public final Handler a() {
        Handler handler;
        HashMap hashMap = o;
        synchronized (hashMap) {
            if (!hashMap.containsKey(this.c)) {
                HandlerThread handlerThread = new HandlerThread(this.c, 10);
                handlerThread.start();
                hashMap.put(this.c, new Handler(handlerThread.getLooper()));
            }
            handler = (Handler) hashMap.get(this.c);
        }
        return handler;
    }

    public final void c(zfd zfdVar, TaskCompletionSource taskCompletionSource) {
        a().post(new dgd(this, zfdVar.c(), taskCompletionSource, zfdVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new ned(this, (byte) 1));
    }

    public final void e() {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
