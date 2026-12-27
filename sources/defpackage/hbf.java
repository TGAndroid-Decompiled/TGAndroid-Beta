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
public final class hbf {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final qcf b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final ycf i;
    public fra m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final ucf k = new IBinder.DeathRecipient() {
        @Override
        public final void binderDied() {
            hbf hbfVar = hbf.this;
            int i = 0;
            hbfVar.b.b("reportBinderDeath", new Object[0]);
            if (hbfVar.j.get() == null) {
                hbfVar.b.b("%s : Binder has died.", hbfVar.c);
                ArrayList arrayList = hbfVar.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((scf) obj).a(new RemoteException(String.valueOf(hbfVar.c).concat(" : Binder has died.")));
                }
                hbfVar.d.clear();
                synchronized (hbfVar.f) {
                    hbfVar.e();
                }
                return;
            }
            zwd.f();
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    public hbf(Context context, qcf qcfVar, String str, Intent intent, ycf ycfVar) {
        this.a = context;
        this.b = qcfVar;
        this.c = str;
        this.h = intent;
        this.i = ycfVar;
    }

    public static void b(hbf hbfVar, scf scfVar) {
        IInterface iInterface = hbfVar.n;
        qcf qcfVar = hbfVar.b;
        ArrayList arrayList = hbfVar.d;
        int i = 0;
        if (iInterface == null && !hbfVar.g) {
            qcfVar.b("Initiate binding to the service.", new Object[0]);
            arrayList.add(scfVar);
            fra fraVar = new fra(hbfVar, (byte) 1);
            hbfVar.m = fraVar;
            hbfVar.g = true;
            if (!hbfVar.a.bindService(hbfVar.h, fraVar, 1)) {
                qcfVar.b("Failed to bind to the service.", new Object[0]);
                hbfVar.g = false;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((scf) obj).a(new RuntimeException("Failed to bind to the service."));
                }
                arrayList.clear();
            }
        } else if (hbfVar.g) {
            qcfVar.b("Waiting to bind to the service.", new Object[0]);
            arrayList.add(scfVar);
        } else {
            scfVar.run();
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

    public final void c(scf scfVar, TaskCompletionSource taskCompletionSource) {
        a().post(new wcf(this, scfVar.c(), taskCompletionSource, scfVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new gbf(this, (byte) 1));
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
