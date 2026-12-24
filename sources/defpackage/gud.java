package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
public final class gud extends gc5 implements sud {
    public a1c H;
    public final ru I;
    public Set J;
    public final am4 K;
    public final ru L;
    public final n46 M;
    public final oo4 N;
    public final ArrayList O;
    public Integer P;
    public final ab7 Q;
    public final ReentrantLock b;
    public final xvd c;
    public tud d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final eud x;
    public final cc5 y;

    public gud(Context context, ReentrantLock reentrantLock, Looper looper, am4 am4Var, ru ruVar, ArrayList arrayList, ArrayList arrayList2, ru ruVar2, int i, ArrayList arrayList3) {
        cc5 cc5Var = cc5.e;
        n46 n46Var = hvd.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.J = new HashSet();
        this.N = new oo4((byte) 13);
        this.P = null;
        ?? obj = new Object();
        obj.a = this;
        this.f = context;
        this.b = reentrantLock;
        this.c = new xvd(looper, obj);
        this.h = looper;
        int i2 = 0;
        this.x = new eud(this, looper, (byte) 0);
        this.y = cc5Var;
        this.e = -1;
        this.L = ruVar;
        this.I = ruVar2;
        this.O = arrayList3;
        this.Q = new ab7((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            ec5 ec5Var = (ec5) obj2;
            xvd xvdVar = this.c;
            xvdVar.getClass();
            zkf.h(ec5Var);
            synchronized (xvdVar.r) {
                ArrayList arrayList4 = xvdVar.b;
                if (arrayList4.contains(ec5Var)) {
                    String valueOf = String.valueOf(ec5Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(ec5Var);
                }
            }
            if (xvdVar.a.a()) {
                rq9 rq9Var = xvdVar.n;
                rq9Var.sendMessage(rq9Var.obtainMessage(1, ec5Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            this.c.a((fc5) obj3);
        }
        this.K = am4Var;
        this.M = n46Var;
    }

    public static int g(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            yb5 yb5Var = (yb5) it.next();
            z2 |= yb5Var.w();
            z3 |= yb5Var instanceof wwd;
        }
        if (z2) {
            if (z3 && z) {
                return 2;
            }
            return 1;
        }
        return 3;
    }

    @Override
    public final void O(android.os.Bundle r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gud.O(android.os.Bundle):void");
    }

    @Override
    public final boolean a(swd swdVar) {
        tud tudVar = this.d;
        if (tudVar != null && tudVar.a(swdVar)) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        tud tudVar = this.d;
        if (tudVar != null) {
            tudVar.f();
        }
    }

    public final void c() {
        boolean z;
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            int i = this.e;
            Integer num = this.P;
            int i2 = 2;
            boolean z2 = false;
            if (i >= 0) {
                if (num != null) {
                    z = true;
                } else {
                    z = false;
                }
                zkf.j("Sign-in mode should have been set explicitly by auto-manage.", z);
            } else if (num == null) {
                this.P = Integer.valueOf(g(this.I.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.P;
            zkf.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue != 3 && intValue != 1) {
                if (intValue != 2) {
                    i2 = intValue;
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i2);
                    zkf.a(sb.toString(), z2);
                    i(i2);
                    k();
                    reentrantLock.unlock();
                }
            } else {
                i2 = intValue;
            }
            z2 = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            zkf.a(sb2.toString(), z2);
            i(i2);
            k();
            reentrantLock.unlock();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            this.Q.U();
            tud tudVar = this.d;
            if (tudVar != null) {
                tudVar.d();
            }
            Set<gl6> set = (Set) this.N.b;
            for (gl6 gl6Var : set) {
                gl6Var.b = null;
            }
            set.clear();
            LinkedList<fj0> linkedList = this.n;
            for (fj0 fj0Var : linkedList) {
                fj0Var.g.set(null);
                fj0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                xvd xvdVar = this.c;
                xvdVar.e = false;
                xvdVar.f.incrementAndGet();
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    public final boolean e() {
        if (!this.r) {
            return false;
        }
        this.r = false;
        eud eudVar = this.x;
        eudVar.removeMessages(2);
        eudVar.removeMessages(1);
        a1c a1cVar = this.H;
        if (a1cVar != null) {
            a1cVar.b();
            this.H = null;
        }
        return true;
    }

    @Override
    public final void f(vx2 vx2Var) {
        boolean z;
        cc5 cc5Var = this.y;
        Context context = this.f;
        int i = vx2Var.b;
        cc5Var.getClass();
        int i2 = xc5.e;
        if (i == 18) {
            z = true;
        } else if (i == 1) {
            z = xc5.d(context);
        } else {
            z = false;
        }
        if (!z) {
            e();
        }
        if (!this.r) {
            xvd xvdVar = this.c;
            rq9 rq9Var = xvdVar.n;
            if (Looper.myLooper() == rq9Var.getLooper()) {
                rq9Var.removeMessages(1);
                synchronized (xvdVar.r) {
                    ArrayList arrayList = xvdVar.d;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    AtomicInteger atomicInteger = xvdVar.f;
                    int i3 = atomicInteger.get();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        fc5 fc5Var = (fc5) obj;
                        if (!xvdVar.e || atomicInteger.get() != i3) {
                            break;
                        } else if (arrayList.contains(fc5Var)) {
                            fc5Var.onConnectionFailed(vx2Var);
                        }
                    }
                }
                xvdVar.e = false;
                xvdVar.f.incrementAndGet();
                return;
            }
            w5c.h("onConnectionFailure must only be called on the Handler thread");
        }
    }

    public final void h() {
        this.b.lock();
        try {
            if (this.r) {
                k();
            }
        } finally {
            this.b.unlock();
        }
    }

    public final void i(int i) {
        String str;
        ReentrantLock reentrantLock;
        Integer num = this.P;
        if (num == null) {
            this.P = Integer.valueOf(i);
        } else if (num.intValue() != i) {
            int intValue = this.P.intValue();
            String str2 = "SIGN_IN_MODE_REQUIRED";
            if (intValue == 1) {
                str = "SIGN_IN_MODE_REQUIRED";
            } else if (intValue == 2) {
                str = "SIGN_IN_MODE_OPTIONAL";
            } else if (intValue == 3) {
                str = "SIGN_IN_MODE_NONE";
            } else {
                str = "UNKNOWN";
            }
            if (i != 1) {
                if (i == 2) {
                    str2 = "SIGN_IN_MODE_OPTIONAL";
                } else if (i == 3) {
                    str2 = "SIGN_IN_MODE_NONE";
                } else {
                    str2 = "UNKNOWN";
                }
            }
            StringBuilder sb = new StringBuilder(str.length() + str2.length() + 51);
            sb.append("Cannot use sign-in mode: ");
            sb.append(str2);
            sb.append(". Mode was already set to ");
            sb.append(str);
            throw new IllegalStateException(sb.toString());
        }
        if (this.d != null) {
            return;
        }
        ru ruVar = this.I;
        Iterator it = ((ku) ruVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            yb5 yb5Var = (yb5) it.next();
            z |= yb5Var.w();
            z2 |= yb5Var instanceof wwd;
        }
        int intValue2 = this.P.intValue();
        ArrayList arrayList = this.O;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 != 1) {
            if (intValue2 == 2 && z) {
                ?? f5bVar = new f5b(0);
                ?? f5bVar2 = new f5b(0);
                Iterator it2 = ((nu) ruVar.entrySet()).iterator();
                yb5 yb5Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    yb5 yb5Var3 = (yb5) entry.getValue();
                    yb5 yb5Var4 = yb5Var3;
                    yb5Var4.getClass();
                    if (true == (yb5Var4 instanceof wwd)) {
                        yb5Var2 = yb5Var3;
                    }
                    if (yb5Var3.w()) {
                        f5bVar.put((zp) entry.getKey(), yb5Var3);
                    } else {
                        f5bVar2.put((zp) entry.getKey(), yb5Var3);
                    }
                }
                zkf.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !f5bVar.isEmpty());
                ?? f5bVar3 = new f5b(0);
                ?? f5bVar4 = new f5b(0);
                ru ruVar2 = this.L;
                Iterator it3 = ((pu) ruVar2.keySet()).iterator();
                while (it3.hasNext()) {
                    bq bqVar = (bq) it3.next();
                    zp zpVar = bqVar.b;
                    if (f5bVar.containsKey(zpVar)) {
                        f5bVar3.put(bqVar, (Boolean) ruVar2.get(bqVar));
                    } else if (f5bVar2.containsKey(zpVar)) {
                        f5bVar4.put(bqVar, (Boolean) ruVar2.get(bqVar));
                    } else {
                        w5c.h("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                        return;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    cwd cwdVar = (cwd) arrayList.get(i2);
                    bq bqVar2 = cwdVar.a;
                    if (f5bVar3.containsKey(bqVar2)) {
                        arrayList2.add(cwdVar);
                    } else if (f5bVar4.containsKey(bqVar2)) {
                        arrayList3.add(cwdVar);
                    } else {
                        w5c.h("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                        return;
                    }
                }
                this.d = new gwd(this.f, this, reentrantLock2, this.h, this.y, f5bVar, f5bVar2, this.K, this.M, yb5Var2, arrayList2, arrayList3, f5bVar3, f5bVar4);
                return;
            }
            reentrantLock = reentrantLock2;
        } else {
            reentrantLock = reentrantLock2;
            if (z) {
                if (!z2) {
                    ruVar = ruVar;
                } else {
                    w5c.h("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
            } else {
                w5c.h("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            }
        }
        this.d = new lud(this.f, this, reentrantLock, this.h, this.y, ruVar, this.K, this.L, this.M, arrayList, this);
    }

    @Override
    public final void j(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.H == null) {
                    try {
                        cc5 cc5Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        fud fudVar = new fud(this);
                        cc5Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        a1c a1cVar = new a1c(fudVar);
                        ue.w(applicationContext, a1cVar, intentFilter, 2);
                        a1cVar.b = applicationContext;
                        if (!xc5.d(applicationContext)) {
                            fudVar.a();
                            a1cVar.b();
                            a1cVar = null;
                        }
                        this.H = a1cVar;
                    } catch (SecurityException unused) {
                    }
                }
                eud eudVar = this.x;
                eudVar.sendMessageDelayed(eudVar.obtainMessage(1), this.s);
                eudVar.sendMessageDelayed(eudVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.Q.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(ab7.f);
        }
        xvd xvdVar = this.c;
        rq9 rq9Var = xvdVar.n;
        if (Looper.myLooper() == rq9Var.getLooper()) {
            rq9Var.removeMessages(1);
            synchronized (xvdVar.r) {
                xvdVar.h = true;
                ArrayList arrayList = xvdVar.b;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = xvdVar.f;
                int i2 = atomicInteger.get();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    ec5 ec5Var = (ec5) obj;
                    if (!xvdVar.e || atomicInteger.get() != i2) {
                        break;
                    } else if (arrayList.contains(ec5Var)) {
                        ec5Var.onConnectionSuspended(i);
                    }
                }
                xvdVar.c.clear();
                xvdVar.h = false;
            }
            xvdVar.e = false;
            xvdVar.f.incrementAndGet();
            if (i == 2) {
                k();
                return;
            }
            return;
        }
        w5c.h("onUnintentionalDisconnection must only be called on the Handler thread");
    }

    public final void k() {
        this.c.e = true;
        tud tudVar = this.d;
        zkf.h(tudVar);
        tudVar.b();
    }
}
