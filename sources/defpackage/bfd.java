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
public final class bfd {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final kgd b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final sgd i;
    public zha m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final ogd k = new IBinder.DeathRecipient() {
        @Override
        public final void binderDied() {
            bfd bfdVar = bfd.this;
            int i = 0;
            bfdVar.b.b("reportBinderDeath", new Object[0]);
            if (bfdVar.j.get() == null) {
                bfdVar.b.b("%s : Binder has died.", bfdVar.c);
                ArrayList arrayList = bfdVar.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((mgd) obj).a(new RemoteException(String.valueOf(bfdVar.c).concat(" : Binder has died.")));
                }
                bfdVar.d.clear();
                synchronized (bfdVar.f) {
                    bfdVar.e();
                }
                return;
            }
            rfc.e();
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    public bfd(Context context, kgd kgdVar, String str, Intent intent, sgd sgdVar) {
        this.a = context;
        this.b = kgdVar;
        this.c = str;
        this.h = intent;
        this.i = sgdVar;
    }

    public static void b(bfd bfdVar, mgd mgdVar) {
        IInterface iInterface = bfdVar.n;
        kgd kgdVar = bfdVar.b;
        ArrayList arrayList = bfdVar.d;
        int i = 0;
        if (iInterface == null && !bfdVar.g) {
            kgdVar.b("Initiate binding to the service.", new Object[0]);
            arrayList.add(mgdVar);
            zha zhaVar = new zha(bfdVar, (byte) 1);
            bfdVar.m = zhaVar;
            bfdVar.g = true;
            if (!bfdVar.a.bindService(bfdVar.h, zhaVar, 1)) {
                kgdVar.b("Failed to bind to the service.", new Object[0]);
                bfdVar.g = false;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((mgd) obj).a(new RuntimeException("Failed to bind to the service."));
                }
                arrayList.clear();
            }
        } else if (bfdVar.g) {
            kgdVar.b("Waiting to bind to the service.", new Object[0]);
            arrayList.add(mgdVar);
        } else {
            mgdVar.run();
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

    public final void c(mgd mgdVar, TaskCompletionSource taskCompletionSource) {
        a().post(new qgd(this, mgdVar.c(), taskCompletionSource, mgdVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new afd(this, (byte) 1));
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
