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
public final class bsd {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final ktd b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final std i;
    public nra m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final otd k = new IBinder.DeathRecipient() {
        @Override
        public final void binderDied() {
            bsd bsdVar = bsd.this;
            int i = 0;
            bsdVar.b.b("reportBinderDeath", new Object[0]);
            if (bsdVar.j.get() == null) {
                bsdVar.b.b("%s : Binder has died.", bsdVar.c);
                ArrayList arrayList = bsdVar.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((mtd) obj).a(new RemoteException(String.valueOf(bsdVar.c).concat(" : Binder has died.")));
                }
                bsdVar.d.clear();
                synchronized (bsdVar.f) {
                    bsdVar.e();
                }
                return;
            }
            w5c.o();
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    public bsd(Context context, ktd ktdVar, String str, Intent intent, std stdVar) {
        this.a = context;
        this.b = ktdVar;
        this.c = str;
        this.h = intent;
        this.i = stdVar;
    }

    public static void b(bsd bsdVar, mtd mtdVar) {
        IInterface iInterface = bsdVar.n;
        ktd ktdVar = bsdVar.b;
        ArrayList arrayList = bsdVar.d;
        int i = 0;
        if (iInterface == null && !bsdVar.g) {
            ktdVar.b("Initiate binding to the service.", new Object[0]);
            arrayList.add(mtdVar);
            nra nraVar = new nra(bsdVar, (byte) 1);
            bsdVar.m = nraVar;
            bsdVar.g = true;
            if (!bsdVar.a.bindService(bsdVar.h, nraVar, 1)) {
                ktdVar.b("Failed to bind to the service.", new Object[0]);
                bsdVar.g = false;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((mtd) obj).a(new RuntimeException("Failed to bind to the service."));
                }
                arrayList.clear();
            }
        } else if (bsdVar.g) {
            ktdVar.b("Waiting to bind to the service.", new Object[0]);
            arrayList.add(mtdVar);
        } else {
            mtdVar.run();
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

    public final void c(mtd mtdVar, TaskCompletionSource taskCompletionSource) {
        a().post(new qtd(this, mtdVar.c(), taskCompletionSource, mtdVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new asd(this, (byte) 1));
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
