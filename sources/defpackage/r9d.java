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
public final class r9d {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final abd b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final ibd i;
    public rda m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final ebd k = new IBinder.DeathRecipient() {
        @Override
        public final void binderDied() {
            r9d r9dVar = r9d.this;
            int i = 0;
            r9dVar.b.b("reportBinderDeath", new Object[0]);
            if (r9dVar.j.get() == null) {
                r9dVar.b.b("%s : Binder has died.", r9dVar.c);
                ArrayList arrayList = r9dVar.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((cbd) obj).a(new RemoteException(String.valueOf(r9dVar.c).concat(" : Binder has died.")));
                }
                r9dVar.d.clear();
                synchronized (r9dVar.f) {
                    r9dVar.e();
                }
                return;
            }
            nic.d();
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    public r9d(Context context, abd abdVar, String str, Intent intent, ibd ibdVar) {
        this.a = context;
        this.b = abdVar;
        this.c = str;
        this.h = intent;
        this.i = ibdVar;
    }

    public static void b(r9d r9dVar, cbd cbdVar) {
        IInterface iInterface = r9dVar.n;
        abd abdVar = r9dVar.b;
        ArrayList arrayList = r9dVar.d;
        int i = 0;
        if (iInterface == null && !r9dVar.g) {
            abdVar.b("Initiate binding to the service.", new Object[0]);
            arrayList.add(cbdVar);
            rda rdaVar = new rda(r9dVar, (byte) 1);
            r9dVar.m = rdaVar;
            r9dVar.g = true;
            if (!r9dVar.a.bindService(r9dVar.h, rdaVar, 1)) {
                abdVar.b("Failed to bind to the service.", new Object[0]);
                r9dVar.g = false;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((cbd) obj).a(new RuntimeException("Failed to bind to the service."));
                }
                arrayList.clear();
            }
        } else if (r9dVar.g) {
            abdVar.b("Waiting to bind to the service.", new Object[0]);
            arrayList.add(cbdVar);
        } else {
            cbdVar.run();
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

    public final void c(cbd cbdVar, TaskCompletionSource taskCompletionSource) {
        a().post(new gbd(this, cbdVar.c(), taskCompletionSource, cbdVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new q9d(this, (byte) 1));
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
