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
public final class qad {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final zbd b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final hcd i;
    public gea m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final dcd k = new IBinder.DeathRecipient() {
        @Override
        public final void binderDied() {
            qad qadVar = qad.this;
            int i = 0;
            qadVar.b.b("reportBinderDeath", new Object[0]);
            if (qadVar.j.get() == null) {
                qadVar.b.b("%s : Binder has died.", qadVar.c);
                ArrayList arrayList = qadVar.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((bcd) obj).a(new RemoteException(String.valueOf(qadVar.c).concat(" : Binder has died.")));
                }
                qadVar.d.clear();
                synchronized (qadVar.f) {
                    qadVar.e();
                }
                return;
            }
            rkc.c();
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    public qad(Context context, zbd zbdVar, String str, Intent intent, hcd hcdVar) {
        this.a = context;
        this.b = zbdVar;
        this.c = str;
        this.h = intent;
        this.i = hcdVar;
    }

    public static void b(qad qadVar, bcd bcdVar) {
        IInterface iInterface = qadVar.n;
        zbd zbdVar = qadVar.b;
        ArrayList arrayList = qadVar.d;
        int i = 0;
        if (iInterface == null && !qadVar.g) {
            zbdVar.b("Initiate binding to the service.", new Object[0]);
            arrayList.add(bcdVar);
            gea geaVar = new gea(qadVar, (byte) 1);
            qadVar.m = geaVar;
            qadVar.g = true;
            if (!qadVar.a.bindService(qadVar.h, geaVar, 1)) {
                zbdVar.b("Failed to bind to the service.", new Object[0]);
                qadVar.g = false;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((bcd) obj).a(new RuntimeException("Failed to bind to the service."));
                }
                arrayList.clear();
            }
        } else if (qadVar.g) {
            zbdVar.b("Waiting to bind to the service.", new Object[0]);
            arrayList.add(bcdVar);
        } else {
            bcdVar.run();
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

    public final void c(bcd bcdVar, TaskCompletionSource taskCompletionSource) {
        a().post(new fcd(this, bcdVar.c(), taskCompletionSource, bcdVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new pad(this, (byte) 1));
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
