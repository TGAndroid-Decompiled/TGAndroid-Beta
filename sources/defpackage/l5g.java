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
public final class l5g {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final u6g b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final c7g i;
    public wia m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final y6g k = new IBinder.DeathRecipient() {
        @Override
        public final void binderDied() {
            l5g l5gVar = l5g.this;
            int i = 0;
            l5gVar.b.b("reportBinderDeath", new Object[0]);
            if (l5gVar.j.get() == null) {
                l5gVar.b.b("%s : Binder has died.", l5gVar.c);
                ArrayList arrayList = l5gVar.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((w6g) obj).a(new RemoteException(String.valueOf(l5gVar.c).concat(" : Binder has died.")));
                }
                l5gVar.d.clear();
                synchronized (l5gVar.f) {
                    l5gVar.e();
                }
                return;
            }
            cze.e();
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    public l5g(Context context, u6g u6gVar, String str, Intent intent, c7g c7gVar) {
        this.a = context;
        this.b = u6gVar;
        this.c = str;
        this.h = intent;
        this.i = c7gVar;
    }

    public static void b(l5g l5gVar, w6g w6gVar) {
        IInterface iInterface = l5gVar.n;
        u6g u6gVar = l5gVar.b;
        ArrayList arrayList = l5gVar.d;
        int i = 0;
        if (iInterface == null && !l5gVar.g) {
            u6gVar.b("Initiate binding to the service.", new Object[0]);
            arrayList.add(w6gVar);
            wia wiaVar = new wia(l5gVar, (byte) 1);
            l5gVar.m = wiaVar;
            l5gVar.g = true;
            if (!l5gVar.a.bindService(l5gVar.h, wiaVar, 1)) {
                u6gVar.b("Failed to bind to the service.", new Object[0]);
                l5gVar.g = false;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((w6g) obj).a(new RuntimeException("Failed to bind to the service."));
                }
                arrayList.clear();
            }
        } else if (l5gVar.g) {
            u6gVar.b("Waiting to bind to the service.", new Object[0]);
            arrayList.add(w6gVar);
        } else {
            w6gVar.run();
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

    public final void c(w6g w6gVar, TaskCompletionSource taskCompletionSource) {
        a().post(new a7g(this, w6gVar.c(), taskCompletionSource, w6gVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new k5g(this, (byte) 1));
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
