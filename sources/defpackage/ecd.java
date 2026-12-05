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
public final class ecd {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final ndd b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final vdd i;
    public nfa m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final rdd k = new IBinder.DeathRecipient() {
        @Override
        public final void binderDied() {
            ecd ecdVar = ecd.this;
            int i = 0;
            ecdVar.b.b("reportBinderDeath", new Object[0]);
            if (ecdVar.j.get() == null) {
                ecdVar.b.b("%s : Binder has died.", ecdVar.c);
                ArrayList arrayList = ecdVar.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((pdd) obj).a(new RemoteException(String.valueOf(ecdVar.c).concat(" : Binder has died.")));
                }
                ecdVar.d.clear();
                synchronized (ecdVar.f) {
                    ecdVar.e();
                }
                return;
            }
            ucc.d();
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    public ecd(Context context, ndd nddVar, String str, Intent intent, vdd vddVar) {
        this.a = context;
        this.b = nddVar;
        this.c = str;
        this.h = intent;
        this.i = vddVar;
    }

    public static void b(ecd ecdVar, pdd pddVar) {
        IInterface iInterface = ecdVar.n;
        ndd nddVar = ecdVar.b;
        ArrayList arrayList = ecdVar.d;
        int i = 0;
        if (iInterface == null && !ecdVar.g) {
            nddVar.b("Initiate binding to the service.", new Object[0]);
            arrayList.add(pddVar);
            nfa nfaVar = new nfa(ecdVar, (byte) 1);
            ecdVar.m = nfaVar;
            ecdVar.g = true;
            if (!ecdVar.a.bindService(ecdVar.h, nfaVar, 1)) {
                nddVar.b("Failed to bind to the service.", new Object[0]);
                ecdVar.g = false;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((pdd) obj).a(new RuntimeException("Failed to bind to the service."));
                }
                arrayList.clear();
            }
        } else if (ecdVar.g) {
            nddVar.b("Waiting to bind to the service.", new Object[0]);
            arrayList.add(pddVar);
        } else {
            pddVar.run();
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

    public final void c(pdd pddVar, TaskCompletionSource taskCompletionSource) {
        a().post(new tdd(this, pddVar.c(), taskCompletionSource, pddVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new dcd(this, (byte) 1));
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
