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
public final class n9d {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final wad b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final ebd i;
    public nda m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final abd k = new IBinder.DeathRecipient() {
        @Override
        public final void binderDied() {
            n9d n9dVar = n9d.this;
            int i = 0;
            n9dVar.b.b("reportBinderDeath", new Object[0]);
            if (n9dVar.j.get() == null) {
                n9dVar.b.b("%s : Binder has died.", n9dVar.c);
                ArrayList arrayList = n9dVar.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((yad) obj).a(new RemoteException(String.valueOf(n9dVar.c).concat(" : Binder has died.")));
                }
                n9dVar.d.clear();
                synchronized (n9dVar.f) {
                    n9dVar.e();
                }
                return;
            }
            hic.d();
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    public n9d(Context context, wad wadVar, String str, Intent intent, ebd ebdVar) {
        this.a = context;
        this.b = wadVar;
        this.c = str;
        this.h = intent;
        this.i = ebdVar;
    }

    public static void b(n9d n9dVar, yad yadVar) {
        IInterface iInterface = n9dVar.n;
        wad wadVar = n9dVar.b;
        ArrayList arrayList = n9dVar.d;
        int i = 0;
        if (iInterface == null && !n9dVar.g) {
            wadVar.b("Initiate binding to the service.", new Object[0]);
            arrayList.add(yadVar);
            nda ndaVar = new nda(n9dVar, (byte) 1);
            n9dVar.m = ndaVar;
            n9dVar.g = true;
            if (!n9dVar.a.bindService(n9dVar.h, ndaVar, 1)) {
                wadVar.b("Failed to bind to the service.", new Object[0]);
                n9dVar.g = false;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((yad) obj).a(new RuntimeException("Failed to bind to the service."));
                }
                arrayList.clear();
            }
        } else if (n9dVar.g) {
            wadVar.b("Waiting to bind to the service.", new Object[0]);
            arrayList.add(yadVar);
        } else {
            yadVar.run();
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

    public final void c(yad yadVar, TaskCompletionSource taskCompletionSource) {
        a().post(new cbd(this, yadVar.c(), taskCompletionSource, yadVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new m9d(this, (byte) 1));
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
