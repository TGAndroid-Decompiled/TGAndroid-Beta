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
public final class v6d {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final e8d b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final m8d i;
    public gba m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final i8d k = new IBinder.DeathRecipient() {
        @Override
        public final void binderDied() {
            v6d v6dVar = v6d.this;
            int i = 0;
            v6dVar.b.b("reportBinderDeath", new Object[0]);
            if (v6dVar.j.get() == null) {
                v6dVar.b.b("%s : Binder has died.", v6dVar.c);
                ArrayList arrayList = v6dVar.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((g8d) obj).a(new RemoteException(String.valueOf(v6dVar.c).concat(" : Binder has died.")));
                }
                v6dVar.d.clear();
                synchronized (v6dVar.f) {
                    v6dVar.e();
                }
                return;
            }
            wtb.o();
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    public v6d(Context context, e8d e8dVar, String str, Intent intent, m8d m8dVar) {
        this.a = context;
        this.b = e8dVar;
        this.c = str;
        this.h = intent;
        this.i = m8dVar;
    }

    public static void b(v6d v6dVar, g8d g8dVar) {
        IInterface iInterface = v6dVar.n;
        e8d e8dVar = v6dVar.b;
        ArrayList arrayList = v6dVar.d;
        int i = 0;
        if (iInterface == null && !v6dVar.g) {
            e8dVar.b("Initiate binding to the service.", new Object[0]);
            arrayList.add(g8dVar);
            gba gbaVar = new gba(v6dVar, (byte) 1);
            v6dVar.m = gbaVar;
            v6dVar.g = true;
            if (!v6dVar.a.bindService(v6dVar.h, gbaVar, 1)) {
                e8dVar.b("Failed to bind to the service.", new Object[0]);
                v6dVar.g = false;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((g8d) obj).a(new RuntimeException("Failed to bind to the service."));
                }
                arrayList.clear();
            }
        } else if (v6dVar.g) {
            e8dVar.b("Waiting to bind to the service.", new Object[0]);
            arrayList.add(g8dVar);
        } else {
            g8dVar.run();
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

    public final void c(g8d g8dVar, TaskCompletionSource taskCompletionSource) {
        a().post(new k8d(this, g8dVar.c(), taskCompletionSource, g8dVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new u6d(this, (byte) 1));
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
