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
public final class ucd extends x35 implements gdd {
    public mmb E;
    public final ct F;
    public Set G;
    public final ag4 H;
    public final ct I;
    public final nv5 J;
    public final ap3 K;
    public final ArrayList L;
    public Integer M;
    public final o17 N;
    public final ReentrantLock b;
    public final led c;
    public hdd d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final scd x;
    public final t35 y;

    public ucd(Context context, ReentrantLock reentrantLock, Looper looper, ag4 ag4Var, ct ctVar, ArrayList arrayList, ArrayList arrayList2, ct ctVar2, int i, ArrayList arrayList3) {
        t35 t35Var = t35.e;
        nv5 nv5Var = vdd.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new ap3((byte) 13);
        this.M = null;
        yc9 yc9Var = new yc9(this, (byte) 20);
        this.f = context;
        this.b = reentrantLock;
        this.c = new led(looper, yc9Var);
        this.h = looper;
        int i2 = 0;
        this.x = new scd(this, looper, (byte) 0);
        this.y = t35Var;
        this.e = -1;
        this.I = ctVar;
        this.F = ctVar2;
        this.L = arrayList3;
        this.N = new o17((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            v35 v35Var = (v35) obj;
            led ledVar = this.c;
            ledVar.getClass();
            u2f.h(v35Var);
            synchronized (ledVar.r) {
                ArrayList arrayList4 = ledVar.b;
                if (arrayList4.contains(v35Var)) {
                    String valueOf = String.valueOf(v35Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(v35Var);
                }
            }
            if (ledVar.a.p()) {
                le9 le9Var = ledVar.n;
                le9Var.sendMessage(le9Var.obtainMessage(1, v35Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((w35) obj2);
        }
        this.H = ag4Var;
        this.J = nv5Var;
    }

    public static int g(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            o35 o35Var = (o35) it.next();
            z2 |= o35Var.w();
            z3 |= o35Var instanceof ifd;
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
    public final boolean a(efd efdVar) {
        hdd hddVar = this.d;
        if (hddVar != null && hddVar.b(efdVar)) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        hdd hddVar = this.d;
        if (hddVar != null) {
            hddVar.f();
        }
    }

    public final void c() {
        boolean z;
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            int i = this.e;
            Integer num = this.M;
            int i2 = 2;
            boolean z2 = false;
            if (i >= 0) {
                if (num != null) {
                    z = true;
                } else {
                    z = false;
                }
                u2f.j("Sign-in mode should have been set explicitly by auto-manage.", z);
            } else if (num == null) {
                this.M = Integer.valueOf(g(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            u2f.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue != 3 && intValue != 1) {
                if (intValue != 2) {
                    i2 = intValue;
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i2);
                    u2f.a(sb.toString(), z2);
                    i(i2);
                    j();
                    reentrantLock.unlock();
                }
            } else {
                i2 = intValue;
            }
            z2 = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            u2f.a(sb2.toString(), z2);
            i(i2);
            j();
            reentrantLock.unlock();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            this.N.Y();
            hdd hddVar = this.d;
            if (hddVar != null) {
                hddVar.d();
            }
            Set<zb6> set = (Set) this.K.b;
            for (zb6 zb6Var : set) {
                zb6Var.b = null;
            }
            set.clear();
            LinkedList<ih0> linkedList = this.n;
            for (ih0 ih0Var : linkedList) {
                ih0Var.g.set(null);
                ih0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                led ledVar = this.c;
                ledVar.e = false;
                ledVar.f.incrementAndGet();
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
        scd scdVar = this.x;
        scdVar.removeMessages(2);
        scdVar.removeMessages(1);
        mmb mmbVar = this.E;
        if (mmbVar != null) {
            mmbVar.b();
            this.E = null;
        }
        return true;
    }

    @Override
    public final void f(su2 su2Var) {
        boolean z;
        t35 t35Var = this.y;
        Context context = this.f;
        int i = su2Var.b;
        t35Var.getClass();
        int i2 = n45.e;
        if (i == 18) {
            z = true;
        } else if (i == 1) {
            z = n45.d(context);
        } else {
            z = false;
        }
        if (!z) {
            e();
        }
        if (!this.r) {
            led ledVar = this.c;
            le9 le9Var = ledVar.n;
            if (Looper.myLooper() == le9Var.getLooper()) {
                le9Var.removeMessages(1);
                synchronized (ledVar.r) {
                    ArrayList arrayList = ledVar.d;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    AtomicInteger atomicInteger = ledVar.f;
                    int i3 = atomicInteger.get();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        w35 w35Var = (w35) obj;
                        if (!ledVar.e || atomicInteger.get() != i3) {
                            break;
                        } else if (arrayList.contains(w35Var)) {
                            w35Var.onConnectionFailed(su2Var);
                        }
                    }
                }
                ledVar.e = false;
                ledVar.f.incrementAndGet();
                return;
            }
            knb.g("onConnectionFailure must only be called on the Handler thread");
        }
    }

    @Override
    public final void g1(android.os.Bundle r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ucd.g1(android.os.Bundle):void");
    }

    public final void h() {
        this.b.lock();
        try {
            if (this.r) {
                j();
            }
        } finally {
            this.b.unlock();
        }
    }

    public final void i(int i) {
        String str;
        ReentrantLock reentrantLock;
        Integer num = this.M;
        if (num == null) {
            this.M = Integer.valueOf(i);
        } else if (num.intValue() != i) {
            int intValue = this.M.intValue();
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
        ct ctVar = this.F;
        Iterator it = ((ws) ctVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            o35 o35Var = (o35) it.next();
            z |= o35Var.w();
            z2 |= o35Var instanceof ifd;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 != 1) {
            if (intValue2 == 2 && z) {
                ?? lraVar = new lra(0);
                ?? lraVar2 = new lra(0);
                Iterator it2 = ((ys) ctVar.entrySet()).iterator();
                o35 o35Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    o35 o35Var3 = (o35) entry.getValue();
                    o35 o35Var4 = o35Var3;
                    o35Var4.getClass();
                    if (true == (o35Var4 instanceof ifd)) {
                        o35Var2 = o35Var3;
                    }
                    if (o35Var3.w()) {
                        lraVar.put((lo) entry.getKey(), o35Var3);
                    } else {
                        lraVar2.put((lo) entry.getKey(), o35Var3);
                    }
                }
                u2f.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !lraVar.isEmpty());
                ?? lraVar3 = new lra(0);
                ?? lraVar4 = new lra(0);
                ct ctVar2 = this.I;
                Iterator it3 = ((at) ctVar2.keySet()).iterator();
                while (it3.hasNext()) {
                    no noVar = (no) it3.next();
                    lo loVar = noVar.b;
                    if (lraVar.containsKey(loVar)) {
                        lraVar3.put(noVar, (Boolean) ctVar2.get(noVar));
                    } else if (lraVar2.containsKey(loVar)) {
                        lraVar4.put(noVar, (Boolean) ctVar2.get(noVar));
                    } else {
                        knb.g("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                        return;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ped pedVar = (ped) arrayList.get(i2);
                    no noVar2 = pedVar.a;
                    if (lraVar3.containsKey(noVar2)) {
                        arrayList2.add(pedVar);
                    } else if (lraVar4.containsKey(noVar2)) {
                        arrayList3.add(pedVar);
                    } else {
                        knb.g("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                        return;
                    }
                }
                this.d = new sed(this.f, this, reentrantLock2, this.h, this.y, lraVar, lraVar2, this.H, this.J, o35Var2, arrayList2, arrayList3, lraVar3, lraVar4);
                return;
            }
            reentrantLock = reentrantLock2;
        } else {
            reentrantLock = reentrantLock2;
            if (z) {
                if (!z2) {
                    ctVar = ctVar;
                } else {
                    knb.g("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
            } else {
                knb.g("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            }
        }
        this.d = new zcd(this.f, this, reentrantLock, this.h, this.y, ctVar, this.H, this.I, this.J, arrayList, this);
    }

    public final void j() {
        this.c.e = true;
        hdd hddVar = this.d;
        u2f.h(hddVar);
        hddVar.a();
    }

    @Override
    public final void z0(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.E == null) {
                    try {
                        t35 t35Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        tcd tcdVar = new tcd(this);
                        t35Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        mmb mmbVar = new mmb(tcdVar);
                        es.n(applicationContext, mmbVar, intentFilter);
                        mmbVar.b = applicationContext;
                        if (!n45.d(applicationContext)) {
                            tcdVar.a();
                            mmbVar.b();
                            mmbVar = null;
                        }
                        this.E = mmbVar;
                    } catch (SecurityException unused) {
                    }
                }
                scd scdVar = this.x;
                scdVar.sendMessageDelayed(scdVar.obtainMessage(1), this.s);
                scdVar.sendMessageDelayed(scdVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(o17.f);
        }
        led ledVar = this.c;
        le9 le9Var = ledVar.n;
        if (Looper.myLooper() == le9Var.getLooper()) {
            le9Var.removeMessages(1);
            synchronized (ledVar.r) {
                ledVar.h = true;
                ArrayList arrayList = ledVar.b;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = ledVar.f;
                int i2 = atomicInteger.get();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    v35 v35Var = (v35) obj;
                    if (!ledVar.e || atomicInteger.get() != i2) {
                        break;
                    } else if (arrayList.contains(v35Var)) {
                        v35Var.onConnectionSuspended(i);
                    }
                }
                ledVar.c.clear();
                ledVar.h = false;
            }
            ledVar.e = false;
            ledVar.f.incrementAndGet();
            if (i == 2) {
                j();
                return;
            }
            return;
        }
        knb.g("onUnintentionalDisconnection must only be called on the Handler thread");
    }
}
