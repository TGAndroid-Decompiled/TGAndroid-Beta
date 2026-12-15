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
public final class ghd extends k65 implements shd {
    public xqb E;
    public final pt F;
    public Set G;
    public final hh4 H;
    public final pt I;
    public final dy5 J;
    public final w64 K;
    public final ArrayList L;
    public Integer M;
    public final x37 N;
    public final ReentrantLock b;
    public final xid c;
    public thd d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final ehd x;
    public final g65 y;

    public ghd(Context context, ReentrantLock reentrantLock, Looper looper, hh4 hh4Var, pt ptVar, ArrayList arrayList, ArrayList arrayList2, pt ptVar2, int i, ArrayList arrayList3) {
        g65 g65Var = g65.e;
        dy5 dy5Var = hid.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new w64((byte) 13);
        this.M = null;
        nx8 nx8Var = new nx8(this, (byte) 29);
        this.f = context;
        this.b = reentrantLock;
        this.c = new xid(looper, nx8Var);
        this.h = looper;
        int i2 = 0;
        this.x = new ehd(this, looper, (byte) 0);
        this.y = g65Var;
        this.e = -1;
        this.I = ptVar;
        this.F = ptVar2;
        this.L = arrayList3;
        this.N = new x37((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            i65 i65Var = (i65) obj;
            xid xidVar = this.c;
            xidVar.getClass();
            n7f.h(i65Var);
            synchronized (xidVar.r) {
                ArrayList arrayList4 = xidVar.b;
                if (arrayList4.contains(i65Var)) {
                    String valueOf = String.valueOf(i65Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(i65Var);
                }
            }
            if (xidVar.a.P()) {
                di9 di9Var = xidVar.n;
                di9Var.sendMessage(di9Var.obtainMessage(1, i65Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((j65) obj2);
        }
        this.H = hh4Var;
        this.J = dy5Var;
    }

    public static int i(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            b65 b65Var = (b65) it.next();
            z2 |= b65Var.w();
            z3 |= b65Var instanceof vjd;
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
        g65 g65Var = this.y;
        Context context = this.f;
        int i = mv2Var.b;
        g65Var.getClass();
        int i2 = a75.e;
        if (i == 18) {
            z = true;
        } else if (i == 1) {
            z = a75.d(context);
        } else {
            z = false;
        }
        if (!z) {
            h();
        }
        if (!this.r) {
            xid xidVar = this.c;
            di9 di9Var = xidVar.n;
            if (Looper.myLooper() == di9Var.getLooper()) {
                di9Var.removeMessages(1);
                synchronized (xidVar.r) {
                    ArrayList arrayList = xidVar.d;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    AtomicInteger atomicInteger = xidVar.f;
                    int i3 = atomicInteger.get();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        j65 j65Var = (j65) obj;
                        if (!xidVar.e || atomicInteger.get() != i3) {
                            break;
                        } else if (arrayList.contains(j65Var)) {
                            j65Var.onConnectionFailed(mv2Var);
                        }
                    }
                }
                xidVar.e = false;
                xidVar.f.incrementAndGet();
                return;
            }
            vrb.b("onConnectionFailure must only be called on the Handler thread");
        }
    }

    @Override
    public final boolean b(rjd rjdVar) {
        thd thdVar = this.d;
        if (thdVar != null && thdVar.b(rjdVar)) {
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
                        g65 g65Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        fhd fhdVar = new fhd(this);
                        g65Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        xqb xqbVar = new xqb(fhdVar);
                        td.o(applicationContext, xqbVar, intentFilter, 2);
                        xqbVar.b = applicationContext;
                        if (!a75.d(applicationContext)) {
                            fhdVar.a();
                            xqbVar.b();
                            xqbVar = null;
                        }
                        this.E = xqbVar;
                    } catch (SecurityException unused) {
                    }
                }
                ehd ehdVar = this.x;
                ehdVar.sendMessageDelayed(ehdVar.obtainMessage(1), this.s);
                ehdVar.sendMessageDelayed(ehdVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(x37.f);
        }
        xid xidVar = this.c;
        di9 di9Var = xidVar.n;
        if (Looper.myLooper() == di9Var.getLooper()) {
            di9Var.removeMessages(1);
            synchronized (xidVar.r) {
                xidVar.h = true;
                ArrayList arrayList = xidVar.b;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = xidVar.f;
                int i2 = atomicInteger.get();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    i65 i65Var = (i65) obj;
                    if (!xidVar.e || atomicInteger.get() != i2) {
                        break;
                    } else if (arrayList.contains(i65Var)) {
                        i65Var.onConnectionSuspended(i);
                    }
                }
                xidVar.c.clear();
                xidVar.h = false;
            }
            xidVar.e = false;
            xidVar.f.incrementAndGet();
            if (i == 2) {
                l();
                return;
            }
            return;
        }
        vrb.b("onUnintentionalDisconnection must only be called on the Handler thread");
    }

    @Override
    public final void d(android.os.Bundle r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ghd.d(android.os.Bundle):void");
    }

    @Override
    public final void e() {
        thd thdVar = this.d;
        if (thdVar != null) {
            thdVar.e();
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
                n7f.j("Sign-in mode should have been set explicitly by auto-manage.", z);
            } else if (num == null) {
                this.M = Integer.valueOf(i(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            n7f.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue != 3 && intValue != 1) {
                if (intValue != 2) {
                    i2 = intValue;
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i2);
                    n7f.a(sb.toString(), z2);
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
            n7f.a(sb2.toString(), z2);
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
            thd thdVar = this.d;
            if (thdVar != null) {
                thdVar.c();
            }
            Set<te6> set = (Set) this.K.a;
            for (te6 te6Var : set) {
                te6Var.b = null;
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
                xid xidVar = this.c;
                xidVar.e = false;
                xidVar.f.incrementAndGet();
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
        ehd ehdVar = this.x;
        ehdVar.removeMessages(2);
        ehdVar.removeMessages(1);
        xqb xqbVar = this.E;
        if (xqbVar != null) {
            xqbVar.b();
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
            b65 b65Var = (b65) it.next();
            z |= b65Var.w();
            z2 |= b65Var instanceof vjd;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 != 1) {
            if (intValue2 == 2 && z) {
                ?? ovaVar = new ova(0);
                ?? ovaVar2 = new ova(0);
                Iterator it2 = ((lt) ptVar.entrySet()).iterator();
                b65 b65Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    b65 b65Var3 = (b65) entry.getValue();
                    b65 b65Var4 = b65Var3;
                    b65Var4.getClass();
                    if (true == (b65Var4 instanceof vjd)) {
                        b65Var2 = b65Var3;
                    }
                    if (b65Var3.w()) {
                        ovaVar.put((yo) entry.getKey(), b65Var3);
                    } else {
                        ovaVar2.put((yo) entry.getKey(), b65Var3);
                    }
                }
                n7f.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !ovaVar.isEmpty());
                ?? ovaVar3 = new ova(0);
                ?? ovaVar4 = new ova(0);
                pt ptVar2 = this.I;
                Iterator it3 = ((nt) ptVar2.keySet()).iterator();
                while (it3.hasNext()) {
                    ap apVar = (ap) it3.next();
                    yo yoVar = apVar.b;
                    if (ovaVar.containsKey(yoVar)) {
                        ovaVar3.put(apVar, (Boolean) ptVar2.get(apVar));
                    } else if (ovaVar2.containsKey(yoVar)) {
                        ovaVar4.put(apVar, (Boolean) ptVar2.get(apVar));
                    } else {
                        vrb.b("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                        return;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    cjd cjdVar = (cjd) arrayList.get(i2);
                    ap apVar2 = cjdVar.a;
                    if (ovaVar3.containsKey(apVar2)) {
                        arrayList2.add(cjdVar);
                    } else if (ovaVar4.containsKey(apVar2)) {
                        arrayList3.add(cjdVar);
                    } else {
                        vrb.b("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                        return;
                    }
                }
                this.d = new gjd(this.f, this, reentrantLock2, this.h, this.y, ovaVar, ovaVar2, this.H, this.J, b65Var2, arrayList2, arrayList3, ovaVar3, ovaVar4);
                return;
            }
            reentrantLock = reentrantLock2;
        } else {
            reentrantLock = reentrantLock2;
            if (z) {
                if (!z2) {
                    ptVar = ptVar;
                } else {
                    vrb.b("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
            } else {
                vrb.b("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            }
        }
        this.d = new lhd(this.f, this, reentrantLock, this.h, this.y, ptVar, this.H, this.I, this.J, arrayList, this);
    }

    public final void l() {
        this.c.e = true;
        thd thdVar = this.d;
        n7f.h(thdVar);
        thdVar.a();
    }
}
