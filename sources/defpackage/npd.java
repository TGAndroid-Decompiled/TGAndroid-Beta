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
public final class npd {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final wqd b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final erd i;
    public wpa m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final ard k = new IBinder.DeathRecipient() {
        @Override
        public final void binderDied() {
            npd npdVar = npd.this;
            int i = 0;
            npdVar.b.b("reportBinderDeath", new Object[0]);
            if (npdVar.j.get() == null) {
                npdVar.b.b("%s : Binder has died.", npdVar.c);
                ArrayList arrayList = npdVar.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((yqd) obj).a(new RemoteException(String.valueOf(npdVar.c).concat(" : Binder has died.")));
                }
                npdVar.d.clear();
                synchronized (npdVar.f) {
                    npdVar.e();
                }
                return;
            }
            nhc.g();
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    public npd(Context context, wqd wqdVar, String str, Intent intent, erd erdVar) {
        this.a = context;
        this.b = wqdVar;
        this.c = str;
        this.h = intent;
        this.i = erdVar;
    }

    public static void b(npd npdVar, yqd yqdVar) {
        IInterface iInterface = npdVar.n;
        wqd wqdVar = npdVar.b;
        ArrayList arrayList = npdVar.d;
        int i = 0;
        if (iInterface == null && !npdVar.g) {
            wqdVar.b("Initiate binding to the service.", new Object[0]);
            arrayList.add(yqdVar);
            wpa wpaVar = new wpa(npdVar, (byte) 1);
            npdVar.m = wpaVar;
            npdVar.g = true;
            if (!npdVar.a.bindService(npdVar.h, wpaVar, 1)) {
                wqdVar.b("Failed to bind to the service.", new Object[0]);
                npdVar.g = false;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((yqd) obj).a(new RuntimeException("Failed to bind to the service."));
                }
                arrayList.clear();
            }
        } else if (npdVar.g) {
            wqdVar.b("Waiting to bind to the service.", new Object[0]);
            arrayList.add(yqdVar);
        } else {
            yqdVar.run();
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

    public final void c(yqd yqdVar, TaskCompletionSource taskCompletionSource) {
        a().post(new crd(this, yqdVar.c(), taskCompletionSource, yqdVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new mpd(this, (byte) 1));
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
