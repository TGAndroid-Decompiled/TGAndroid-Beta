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
public final class qkd extends s65 implements cld {
    public dtb E;
    public final pt F;
    public Set G;
    public final eh4 H;
    public final pt I;
    public final oy5 J;
    public final zd3 K;
    public final ArrayList L;
    public Integer M;
    public final a57 N;
    public final ReentrantLock b;
    public final hmd c;
    public dld d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final okd x;
    public final o65 y;

    public qkd(Context context, ReentrantLock reentrantLock, Looper looper, eh4 eh4Var, pt ptVar, ArrayList arrayList, ArrayList arrayList2, pt ptVar2, int i, ArrayList arrayList3) {
        o65 o65Var = o65.e;
        oy5 oy5Var = rld.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new zd3((byte) 18);
        this.M = null;
        dgd dgdVar = new dgd(this, (byte) 1);
        this.f = context;
        this.b = reentrantLock;
        this.c = new hmd(looper, dgdVar);
        this.h = looper;
        int i2 = 0;
        this.x = new okd(this, looper, (byte) 0);
        this.y = o65Var;
        this.e = -1;
        this.I = ptVar;
        this.F = ptVar2;
        this.L = arrayList3;
        this.N = new a57((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            q65 q65Var = (q65) obj;
            hmd hmdVar = this.c;
            hmdVar.getClass();
            raf.h(q65Var);
            synchronized (hmdVar.r) {
                ArrayList arrayList4 = hmdVar.b;
                if (arrayList4.contains(q65Var)) {
                    String valueOf = String.valueOf(q65Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(q65Var);
                }
            }
            if (hmdVar.a.a()) {
                yj9 yj9Var = hmdVar.n;
                yj9Var.sendMessage(yj9Var.obtainMessage(1, q65Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((r65) obj2);
        }
        this.H = eh4Var;
        this.J = oy5Var;
    }

    public static int g(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            k65 k65Var = (k65) it.next();
            z2 |= k65Var.w();
            z3 |= k65Var instanceof dnd;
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
    public final boolean a(zmd zmdVar) {
        dld dldVar = this.d;
        if (dldVar != null && dldVar.c(zmdVar)) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        dld dldVar = this.d;
        if (dldVar != null) {
            dldVar.f();
        }
    }

    @Override
    public final void c(kv2 kv2Var) {
        boolean z;
        o65 o65Var = this.y;
        Context context = this.f;
        int i = kv2Var.b;
        o65Var.getClass();
        int i2 = i75.e;
        if (i == 18) {
            z = true;
        } else if (i == 1) {
            z = i75.d(context);
        } else {
            z = false;
        }
        if (!z) {
            f();
        }
        if (!this.r) {
            hmd hmdVar = this.c;
            yj9 yj9Var = hmdVar.n;
            if (Looper.myLooper() == yj9Var.getLooper()) {
                yj9Var.removeMessages(1);
                synchronized (hmdVar.r) {
                    ArrayList arrayList = hmdVar.d;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    AtomicInteger atomicInteger = hmdVar.f;
                    int i3 = atomicInteger.get();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        r65 r65Var = (r65) obj;
                        if (!hmdVar.e || atomicInteger.get() != i3) {
                            break;
                        } else if (arrayList.contains(r65Var)) {
                            r65Var.onConnectionFailed(kv2Var);
                        }
                    }
                }
                hmdVar.e = false;
                hmdVar.f.incrementAndGet();
                return;
            }
            cub.b("onConnectionFailure must only be called on the Handler thread");
        }
    }

    public final void d() {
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
                raf.j("Sign-in mode should have been set explicitly by auto-manage.", z);
            } else if (num == null) {
                this.M = Integer.valueOf(g(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            raf.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue != 3 && intValue != 1) {
                if (intValue != 2) {
                    i2 = intValue;
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i2);
                    raf.a(sb.toString(), z2);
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
            raf.a(sb2.toString(), z2);
            i(i2);
            j();
            reentrantLock.unlock();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void e() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            this.N.b0();
            dld dldVar = this.d;
            if (dldVar != null) {
                dldVar.d();
            }
            Set<ff6> set = (Set) this.K.a;
            for (ff6 ff6Var : set) {
                ff6Var.b = null;
            }
            set.clear();
            LinkedList<th0> linkedList = this.n;
            for (th0 th0Var : linkedList) {
                th0Var.g.set(null);
                th0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                f();
                hmd hmdVar = this.c;
                hmdVar.e = false;
                hmdVar.f.incrementAndGet();
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    public final boolean f() {
        if (!this.r) {
            return false;
        }
        this.r = false;
        okd okdVar = this.x;
        okdVar.removeMessages(2);
        okdVar.removeMessages(1);
        dtb dtbVar = this.E;
        if (dtbVar != null) {
            dtbVar.b();
            this.E = null;
        }
        return true;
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
        pt ptVar = this.F;
        Iterator it = ((jt) ptVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            k65 k65Var = (k65) it.next();
            z |= k65Var.w();
            z2 |= k65Var instanceof dnd;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 != 1) {
            if (intValue2 == 2 && z) {
                ?? nxaVar = new nxa(0);
                ?? nxaVar2 = new nxa(0);
                Iterator it2 = ((lt) ptVar.entrySet()).iterator();
                k65 k65Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    k65 k65Var3 = (k65) entry.getValue();
                    k65 k65Var4 = k65Var3;
                    k65Var4.getClass();
                    if (true == (k65Var4 instanceof dnd)) {
                        k65Var2 = k65Var3;
                    }
                    if (k65Var3.w()) {
                        nxaVar.put((yo) entry.getKey(), k65Var3);
                    } else {
                        nxaVar2.put((yo) entry.getKey(), k65Var3);
                    }
                }
                raf.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !nxaVar.isEmpty());
                ?? nxaVar3 = new nxa(0);
                ?? nxaVar4 = new nxa(0);
                pt ptVar2 = this.I;
                Iterator it3 = ((nt) ptVar2.keySet()).iterator();
                while (it3.hasNext()) {
                    ap apVar = (ap) it3.next();
                    yo yoVar = apVar.b;
                    if (nxaVar.containsKey(yoVar)) {
                        nxaVar3.put(apVar, (Boolean) ptVar2.get(apVar));
                    } else if (nxaVar2.containsKey(yoVar)) {
                        nxaVar4.put(apVar, (Boolean) ptVar2.get(apVar));
                    } else {
                        cub.b("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                        return;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    lmd lmdVar = (lmd) arrayList.get(i2);
                    ap apVar2 = lmdVar.a;
                    if (nxaVar3.containsKey(apVar2)) {
                        arrayList2.add(lmdVar);
                    } else if (nxaVar4.containsKey(apVar2)) {
                        arrayList3.add(lmdVar);
                    } else {
                        cub.b("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                        return;
                    }
                }
                this.d = new omd(this.f, this, reentrantLock2, this.h, this.y, nxaVar, nxaVar2, this.H, this.J, k65Var2, arrayList2, arrayList3, nxaVar3, nxaVar4);
                return;
            }
            reentrantLock = reentrantLock2;
        } else {
            reentrantLock = reentrantLock2;
            if (z) {
                if (!z2) {
                    ptVar = ptVar;
                } else {
                    cub.b("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
            } else {
                cub.b("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            }
        }
        this.d = new vkd(this.f, this, reentrantLock, this.h, this.y, ptVar, this.H, this.I, this.J, arrayList, this);
    }

    public final void j() {
        this.c.e = true;
        dld dldVar = this.d;
        raf.h(dldVar);
        dldVar.a();
    }

    @Override
    public final void n(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.E == null) {
                    try {
                        o65 o65Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        pkd pkdVar = new pkd(this);
                        o65Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        dtb dtbVar = new dtb(pkdVar);
                        td.o(applicationContext, dtbVar, intentFilter, 2);
                        dtbVar.b = applicationContext;
                        if (!i75.d(applicationContext)) {
                            pkdVar.a();
                            dtbVar.b();
                            dtbVar = null;
                        }
                        this.E = dtbVar;
                    } catch (SecurityException unused) {
                    }
                }
                okd okdVar = this.x;
                okdVar.sendMessageDelayed(okdVar.obtainMessage(1), this.s);
                okdVar.sendMessageDelayed(okdVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(a57.f);
        }
        hmd hmdVar = this.c;
        yj9 yj9Var = hmdVar.n;
        if (Looper.myLooper() == yj9Var.getLooper()) {
            yj9Var.removeMessages(1);
            synchronized (hmdVar.r) {
                hmdVar.h = true;
                ArrayList arrayList = hmdVar.b;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = hmdVar.f;
                int i2 = atomicInteger.get();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    q65 q65Var = (q65) obj;
                    if (!hmdVar.e || atomicInteger.get() != i2) {
                        break;
                    } else if (arrayList.contains(q65Var)) {
                        q65Var.onConnectionSuspended(i);
                    }
                }
                hmdVar.c.clear();
                hmdVar.h = false;
            }
            hmdVar.e = false;
            hmdVar.f.incrementAndGet();
            if (i == 2) {
                j();
                return;
            }
            return;
        }
        cub.b("onUnintentionalDisconnection must only be called on the Handler thread");
    }

    @Override
    public final void o(android.os.Bundle r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qkd.o(android.os.Bundle):void");
    }
}
