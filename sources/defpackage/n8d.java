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
public final class n8d {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final w9d b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final ead i;
    public mca m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final aad k = new IBinder.DeathRecipient() {
        @Override
        public final void binderDied() {
            n8d n8dVar = n8d.this;
            int i = 0;
            n8dVar.b.b("reportBinderDeath", new Object[0]);
            if (n8dVar.j.get() == null) {
                n8dVar.b.b("%s : Binder has died.", n8dVar.c);
                ArrayList arrayList = n8dVar.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((y9d) obj).a(new RemoteException(String.valueOf(n8dVar.c).concat(" : Binder has died.")));
                }
                n8dVar.d.clear();
                synchronized (n8dVar.f) {
                    n8dVar.e();
                }
                return;
            }
            fhc.d();
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    public n8d(Context context, w9d w9dVar, String str, Intent intent, ead eadVar) {
        this.a = context;
        this.b = w9dVar;
        this.c = str;
        this.h = intent;
        this.i = eadVar;
    }

    public static void b(n8d n8dVar, y9d y9dVar) {
        IInterface iInterface = n8dVar.n;
        w9d w9dVar = n8dVar.b;
        ArrayList arrayList = n8dVar.d;
        int i = 0;
        if (iInterface == null && !n8dVar.g) {
            w9dVar.b("Initiate binding to the service.", new Object[0]);
            arrayList.add(y9dVar);
            mca mcaVar = new mca(n8dVar, (byte) 1);
            n8dVar.m = mcaVar;
            n8dVar.g = true;
            if (!n8dVar.a.bindService(n8dVar.h, mcaVar, 1)) {
                w9dVar.b("Failed to bind to the service.", new Object[0]);
                n8dVar.g = false;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((y9d) obj).a(new RuntimeException("Failed to bind to the service."));
                }
                arrayList.clear();
            }
        } else if (n8dVar.g) {
            w9dVar.b("Waiting to bind to the service.", new Object[0]);
            arrayList.add(y9dVar);
        } else {
            y9dVar.run();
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

    public final void c(y9d y9dVar, TaskCompletionSource taskCompletionSource) {
        a().post(new cad(this, y9dVar.c(), taskCompletionSource, y9dVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new m8d(this, (byte) 1));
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
