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
public final class bdg {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final keg b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final seg i;
    public pca m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final oeg k = new IBinder.DeathRecipient() {
        @Override
        public final void binderDied() {
            bdg bdgVar = bdg.this;
            int i = 0;
            bdgVar.b.b("reportBinderDeath", new Object[0]);
            if (bdgVar.j.get() == null) {
                bdgVar.b.b("%s : Binder has died.", bdgVar.c);
                ArrayList arrayList = bdgVar.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((meg) obj).a(new RemoteException(String.valueOf(bdgVar.c).concat(" : Binder has died.")));
                }
                bdgVar.d.clear();
                synchronized (bdgVar.f) {
                    bdgVar.e();
                }
                return;
            }
            v8f.e();
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    public bdg(Context context, keg kegVar, String str, Intent intent, seg segVar) {
        this.a = context;
        this.b = kegVar;
        this.c = str;
        this.h = intent;
        this.i = segVar;
    }

    public static void b(bdg bdgVar, meg megVar) {
        IInterface iInterface = bdgVar.n;
        keg kegVar = bdgVar.b;
        ArrayList arrayList = bdgVar.d;
        int i = 0;
        if (iInterface == null && !bdgVar.g) {
            kegVar.b("Initiate binding to the service.", new Object[0]);
            arrayList.add(megVar);
            pca pcaVar = new pca(bdgVar, (byte) 1);
            bdgVar.m = pcaVar;
            bdgVar.g = true;
            if (!bdgVar.a.bindService(bdgVar.h, pcaVar, 1)) {
                kegVar.b("Failed to bind to the service.", new Object[0]);
                bdgVar.g = false;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((meg) obj).a(new RuntimeException("Failed to bind to the service."));
                }
                arrayList.clear();
            }
        } else if (bdgVar.g) {
            kegVar.b("Waiting to bind to the service.", new Object[0]);
            arrayList.add(megVar);
        } else {
            megVar.run();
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

    public final void c(meg megVar, TaskCompletionSource taskCompletionSource) {
        a().post(new qeg(this, megVar.c(), taskCompletionSource, megVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new adg(this, (byte) 1));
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
