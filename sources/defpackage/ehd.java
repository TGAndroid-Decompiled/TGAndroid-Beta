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
public final class ehd extends i65 implements qhd {
    public vqb E;
    public final pt F;
    public Set G;
    public final hh4 H;
    public final pt I;
    public final by5 J;
    public final w64 K;
    public final ArrayList L;
    public Integer M;
    public final v37 N;
    public final ReentrantLock b;
    public final vid c;
    public rhd d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final chd x;
    public final e65 y;

    public ehd(Context context, ReentrantLock reentrantLock, Looper looper, hh4 hh4Var, pt ptVar, ArrayList arrayList, ArrayList arrayList2, pt ptVar2, int i, ArrayList arrayList3) {
        e65 e65Var = e65.e;
        by5 by5Var = fid.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new w64((byte) 13);
        this.M = null;
        lx8 lx8Var = new lx8(this, (byte) 29);
        this.f = context;
        this.b = reentrantLock;
        this.c = new vid(looper, lx8Var);
        this.h = looper;
        int i2 = 0;
        this.x = new chd(this, looper, (byte) 0);
        this.y = e65Var;
        this.e = -1;
        this.I = ptVar;
        this.F = ptVar2;
        this.L = arrayList3;
        this.N = new v37((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            g65 g65Var = (g65) obj;
            vid vidVar = this.c;
            vidVar.getClass();
            l7f.h(g65Var);
            synchronized (vidVar.r) {
                ArrayList arrayList4 = vidVar.b;
                if (arrayList4.contains(g65Var)) {
                    String valueOf = String.valueOf(g65Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(g65Var);
                }
            }
            if (vidVar.a.P()) {
                bi9 bi9Var = vidVar.n;
                bi9Var.sendMessage(bi9Var.obtainMessage(1, g65Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((h65) obj2);
        }
        this.H = hh4Var;
        this.J = by5Var;
    }

    public static int i(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            z55 z55Var = (z55) it.next();
            z2 |= z55Var.w();
            z3 |= z55Var instanceof tjd;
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
    public final void a(mv2 mv2Var) {
        boolean z;
        e65 e65Var = this.y;
        Context context = this.f;
        int i = mv2Var.b;
        e65Var.getClass();
        int i2 = y65.e;
        if (i == 18) {
            z = true;
        } else if (i == 1) {
            z = y65.d(context);
        } else {
            z = false;
        }
        if (!z) {
            h();
        }
        if (!this.r) {
            vid vidVar = this.c;
            bi9 bi9Var = vidVar.n;
            if (Looper.myLooper() == bi9Var.getLooper()) {
                bi9Var.removeMessages(1);
                synchronized (vidVar.r) {
                    ArrayList arrayList = vidVar.d;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    AtomicInteger atomicInteger = vidVar.f;
                    int i3 = atomicInteger.get();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        h65 h65Var = (h65) obj;
                        if (!vidVar.e || atomicInteger.get() != i3) {
                            break;
                        } else if (arrayList.contains(h65Var)) {
                            h65Var.onConnectionFailed(mv2Var);
                        }
                    }
                }
                vidVar.e = false;
                vidVar.f.incrementAndGet();
                return;
            }
            trb.b("onConnectionFailure must only be called on the Handler thread");
        }
    }

    @Override
    public final boolean b(pjd pjdVar) {
        rhd rhdVar = this.d;
        if (rhdVar != null && rhdVar.b(pjdVar)) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.E == null) {
                    try {
                        e65 e65Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        dhd dhdVar = new dhd(this);
                        e65Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        vqb vqbVar = new vqb(dhdVar);
                        td.o(applicationContext, vqbVar, intentFilter, 2);
                        vqbVar.b = applicationContext;
                        if (!y65.d(applicationContext)) {
                            dhdVar.a();
                            vqbVar.b();
                            vqbVar = null;
                        }
                        this.E = vqbVar;
                    } catch (SecurityException unused) {
                    }
                }
                chd chdVar = this.x;
                chdVar.sendMessageDelayed(chdVar.obtainMessage(1), this.s);
                chdVar.sendMessageDelayed(chdVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(v37.f);
        }
        vid vidVar = this.c;
        bi9 bi9Var = vidVar.n;
        if (Looper.myLooper() == bi9Var.getLooper()) {
            bi9Var.removeMessages(1);
            synchronized (vidVar.r) {
                vidVar.h = true;
                ArrayList arrayList = vidVar.b;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = vidVar.f;
                int i2 = atomicInteger.get();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    g65 g65Var = (g65) obj;
                    if (!vidVar.e || atomicInteger.get() != i2) {
                        break;
                    } else if (arrayList.contains(g65Var)) {
                        g65Var.onConnectionSuspended(i);
                    }
                }
                vidVar.c.clear();
                vidVar.h = false;
            }
            vidVar.e = false;
            vidVar.f.incrementAndGet();
            if (i == 2) {
                l();
                return;
            }
            return;
        }
        trb.b("onUnintentionalDisconnection must only be called on the Handler thread");
    }

    @Override
    public final void d(android.os.Bundle r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ehd.d(android.os.Bundle):void");
    }

    @Override
    public final void e() {
        rhd rhdVar = this.d;
        if (rhdVar != null) {
            rhdVar.e();
        }
    }

    public final void f() {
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
                l7f.j("Sign-in mode should have been set explicitly by auto-manage.", z);
            } else if (num == null) {
                this.M = Integer.valueOf(i(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            l7f.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue != 3 && intValue != 1) {
                if (intValue != 2) {
                    i2 = intValue;
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i2);
                    l7f.a(sb.toString(), z2);
                    k(i2);
                    l();
                    reentrantLock.unlock();
                }
            } else {
                i2 = intValue;
            }
            z2 = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            l7f.a(sb2.toString(), z2);
            k(i2);
            l();
            reentrantLock.unlock();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void g() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            this.N.W();
            rhd rhdVar = this.d;
            if (rhdVar != null) {
                rhdVar.c();
            }
            Set<re6> set = (Set) this.K.a;
            for (re6 re6Var : set) {
                re6Var.b = null;
            }
            set.clear();
            LinkedList<th0> linkedList = this.n;
            for (th0 th0Var : linkedList) {
                th0Var.g.set(null);
                th0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                h();
                vid vidVar = this.c;
                vidVar.e = false;
                vidVar.f.incrementAndGet();
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    public final boolean h() {
        if (!this.r) {
            return false;
        }
        this.r = false;
        chd chdVar = this.x;
        chdVar.removeMessages(2);
        chdVar.removeMessages(1);
        vqb vqbVar = this.E;
        if (vqbVar != null) {
            vqbVar.b();
            this.E = null;
        }
        return true;
    }

    public final void j() {
        this.b.lock();
        try {
            if (this.r) {
                l();
            }
        } finally {
            this.b.unlock();
        }
    }

    public final void k(int i) {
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
        pt ptVar = this.F;
        Iterator it = ((jt) ptVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            z55 z55Var = (z55) it.next();
            z |= z55Var.w();
            z2 |= z55Var instanceof tjd;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 != 1) {
            if (intValue2 == 2 && z) {
                ?? mvaVar = new mva(0);
                ?? mvaVar2 = new mva(0);
                Iterator it2 = ((lt) ptVar.entrySet()).iterator();
                z55 z55Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    z55 z55Var3 = (z55) entry.getValue();
                    z55 z55Var4 = z55Var3;
                    z55Var4.getClass();
                    if (true == (z55Var4 instanceof tjd)) {
                        z55Var2 = z55Var3;
                    }
                    if (z55Var3.w()) {
                        mvaVar.put((yo) entry.getKey(), z55Var3);
                    } else {
                        mvaVar2.put((yo) entry.getKey(), z55Var3);
                    }
                }
                l7f.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !mvaVar.isEmpty());
                ?? mvaVar3 = new mva(0);
                ?? mvaVar4 = new mva(0);
                pt ptVar2 = this.I;
                Iterator it3 = ((nt) ptVar2.keySet()).iterator();
                while (it3.hasNext()) {
                    ap apVar = (ap) it3.next();
                    yo yoVar = apVar.b;
                    if (mvaVar.containsKey(yoVar)) {
                        mvaVar3.put(apVar, (Boolean) ptVar2.get(apVar));
                    } else if (mvaVar2.containsKey(yoVar)) {
                        mvaVar4.put(apVar, (Boolean) ptVar2.get(apVar));
                    } else {
                        trb.b("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                        return;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ajd ajdVar = (ajd) arrayList.get(i2);
                    ap apVar2 = ajdVar.a;
                    if (mvaVar3.containsKey(apVar2)) {
                        arrayList2.add(ajdVar);
                    } else if (mvaVar4.containsKey(apVar2)) {
                        arrayList3.add(ajdVar);
                    } else {
                        trb.b("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                        return;
                    }
                }
                this.d = new ejd(this.f, this, reentrantLock2, this.h, this.y, mvaVar, mvaVar2, this.H, this.J, z55Var2, arrayList2, arrayList3, mvaVar3, mvaVar4);
                return;
            }
            reentrantLock = reentrantLock2;
        } else {
            reentrantLock = reentrantLock2;
            if (z) {
                if (!z2) {
                    ptVar = ptVar;
                } else {
                    trb.b("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
            } else {
                trb.b("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            }
        }
        this.d = new jhd(this.f, this, reentrantLock, this.h, this.y, ptVar, this.H, this.I, this.J, arrayList, this);
    }

    public final void l() {
        this.c.e = true;
        rhd rhdVar = this.d;
        l7f.h(rhdVar);
        rhdVar.a();
    }
}
