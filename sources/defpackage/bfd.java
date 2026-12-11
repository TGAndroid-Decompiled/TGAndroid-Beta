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
public final class bfd extends p55 implements nfd {
    public zob E;
    public final ot F;
    public Set G;
    public final qg4 H;
    public final ot I;
    public final cx5 J;
    public final av4 K;
    public final ArrayList L;
    public Integer M;
    public final w27 N;
    public final ReentrantLock b;
    public final sgd c;
    public ofd d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final zed x;
    public final l55 y;

    public bfd(Context context, ReentrantLock reentrantLock, Looper looper, qg4 qg4Var, ot otVar, ArrayList arrayList, ArrayList arrayList2, ot otVar2, int i, ArrayList arrayList3) {
        l55 l55Var = l55.e;
        cx5 cx5Var = cgd.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new av4((byte) 9);
        this.M = null;
        uj9 uj9Var = new uj9(this, (byte) 20);
        this.f = context;
        this.b = reentrantLock;
        this.c = new sgd(looper, uj9Var);
        this.h = looper;
        int i2 = 0;
        this.x = new zed(this, looper, (byte) 0);
        this.y = l55Var;
        this.e = -1;
        this.I = otVar;
        this.F = otVar2;
        this.L = arrayList3;
        this.N = new w27((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            n55 n55Var = (n55) obj;
            sgd sgdVar = this.c;
            sgdVar.getClass();
            f5f.h(n55Var);
            synchronized (sgdVar.r) {
                ArrayList arrayList4 = sgdVar.b;
                if (arrayList4.contains(n55Var)) {
                    String valueOf = String.valueOf(n55Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(n55Var);
                }
            }
            if (sgdVar.a.o()) {
                vg9 vg9Var = sgdVar.n;
                vg9Var.sendMessage(vg9Var.obtainMessage(1, n55Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((o55) obj2);
        }
        this.H = qg4Var;
        this.J = cx5Var;
    }

    public static int f(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            h55 h55Var = (h55) it.next();
            z2 |= h55Var.w();
            z3 |= h55Var instanceof ohd;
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
    public final boolean a(khd khdVar) {
        ofd ofdVar = this.d;
        if (ofdVar != null && ofdVar.b(khdVar)) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        ofd ofdVar = this.d;
        if (ofdVar != null) {
            ofdVar.f();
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
                f5f.j("Sign-in mode should have been set explicitly by auto-manage.", z);
            } else if (num == null) {
                this.M = Integer.valueOf(f(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            f5f.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue != 3 && intValue != 1) {
                if (intValue != 2) {
                    i2 = intValue;
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i2);
                    f5f.a(sb.toString(), z2);
                    h(i2);
                    i();
                    reentrantLock.unlock();
                }
            } else {
                i2 = intValue;
            }
            z2 = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            f5f.a(sb2.toString(), z2);
            h(i2);
            i();
            reentrantLock.unlock();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            this.N.W();
            ofd ofdVar = this.d;
            if (ofdVar != null) {
                ofdVar.d();
            }
            Set<sd6> set = (Set) this.K.a;
            for (sd6 sd6Var : set) {
                sd6Var.b = null;
            }
            set.clear();
            LinkedList<th0> linkedList = this.n;
            for (th0 th0Var : linkedList) {
                th0Var.g.set(null);
                th0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                sgd sgdVar = this.c;
                sgdVar.e = false;
                sgdVar.f.incrementAndGet();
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
        zed zedVar = this.x;
        zedVar.removeMessages(2);
        zedVar.removeMessages(1);
        zob zobVar = this.E;
        if (zobVar != null) {
            zobVar.b();
            this.E = null;
        }
        return true;
    }

    @Override
    public final void e1(android.os.Bundle r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bfd.e1(android.os.Bundle):void");
    }

    public final void g() {
        this.b.lock();
        try {
            if (this.r) {
                i();
            }
        } finally {
            this.b.unlock();
        }
    }

    public final void h(int i) {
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
        ot otVar = this.F;
        Iterator it = ((ht) otVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            h55 h55Var = (h55) it.next();
            z |= h55Var.w();
            z2 |= h55Var instanceof ohd;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 != 1) {
            if (intValue2 == 2 && z) {
                ?? auaVar = new aua(0);
                ?? auaVar2 = new aua(0);
                Iterator it2 = ((kt) otVar.entrySet()).iterator();
                h55 h55Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    h55 h55Var3 = (h55) entry.getValue();
                    h55 h55Var4 = h55Var3;
                    h55Var4.getClass();
                    if (true == (h55Var4 instanceof ohd)) {
                        h55Var2 = h55Var3;
                    }
                    if (h55Var3.w()) {
                        auaVar.put((xo) entry.getKey(), h55Var3);
                    } else {
                        auaVar2.put((xo) entry.getKey(), h55Var3);
                    }
                }
                f5f.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !auaVar.isEmpty());
                ?? auaVar3 = new aua(0);
                ?? auaVar4 = new aua(0);
                ot otVar2 = this.I;
                Iterator it3 = ((mt) otVar2.keySet()).iterator();
                while (it3.hasNext()) {
                    zo zoVar = (zo) it3.next();
                    xo xoVar = zoVar.b;
                    if (auaVar.containsKey(xoVar)) {
                        auaVar3.put(zoVar, (Boolean) otVar2.get(zoVar));
                    } else if (auaVar2.containsKey(xoVar)) {
                        auaVar4.put(zoVar, (Boolean) otVar2.get(zoVar));
                    } else {
                        xpb.d("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                        return;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    wgd wgdVar = (wgd) arrayList.get(i2);
                    zo zoVar2 = wgdVar.a;
                    if (auaVar3.containsKey(zoVar2)) {
                        arrayList2.add(wgdVar);
                    } else if (auaVar4.containsKey(zoVar2)) {
                        arrayList3.add(wgdVar);
                    } else {
                        xpb.d("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                        return;
                    }
                }
                this.d = new zgd(this.f, this, reentrantLock2, this.h, this.y, auaVar, auaVar2, this.H, this.J, h55Var2, arrayList2, arrayList3, auaVar3, auaVar4);
                return;
            }
            reentrantLock = reentrantLock2;
        } else {
            reentrantLock = reentrantLock2;
            if (z) {
                if (!z2) {
                    otVar = otVar;
                } else {
                    xpb.d("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
            } else {
                xpb.d("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            }
        }
        this.d = new gfd(this.f, this, reentrantLock, this.h, this.y, otVar, this.H, this.I, this.J, arrayList, this);
    }

    public final void i() {
        this.c.e = true;
        ofd ofdVar = this.d;
        f5f.h(ofdVar);
        ofdVar.a();
    }

    @Override
    public final void v(av2 av2Var) {
        boolean z;
        l55 l55Var = this.y;
        Context context = this.f;
        int i = av2Var.b;
        l55Var.getClass();
        int i2 = f65.e;
        if (i == 18) {
            z = true;
        } else if (i == 1) {
            z = f65.d(context);
        } else {
            z = false;
        }
        if (!z) {
            e();
        }
        if (!this.r) {
            sgd sgdVar = this.c;
            vg9 vg9Var = sgdVar.n;
            if (Looper.myLooper() == vg9Var.getLooper()) {
                vg9Var.removeMessages(1);
                synchronized (sgdVar.r) {
                    ArrayList arrayList = sgdVar.d;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    AtomicInteger atomicInteger = sgdVar.f;
                    int i3 = atomicInteger.get();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        o55 o55Var = (o55) obj;
                        if (!sgdVar.e || atomicInteger.get() != i3) {
                            break;
                        } else if (arrayList.contains(o55Var)) {
                            o55Var.onConnectionFailed(av2Var);
                        }
                    }
                }
                sgdVar.e = false;
                sgdVar.f.incrementAndGet();
                return;
            }
            xpb.d("onConnectionFailure must only be called on the Handler thread");
        }
    }

    @Override
    public final void z0(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.E == null) {
                    try {
                        l55 l55Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        afd afdVar = new afd(this);
                        l55Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        zob zobVar = new zob(afdVar);
                        sd.o(applicationContext, zobVar, intentFilter, 2);
                        zobVar.b = applicationContext;
                        if (!f65.d(applicationContext)) {
                            afdVar.a();
                            zobVar.b();
                            zobVar = null;
                        }
                        this.E = zobVar;
                    } catch (SecurityException unused) {
                    }
                }
                zed zedVar = this.x;
                zedVar.sendMessageDelayed(zedVar.obtainMessage(1), this.s);
                zedVar.sendMessageDelayed(zedVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(w27.f);
        }
        sgd sgdVar = this.c;
        vg9 vg9Var = sgdVar.n;
        if (Looper.myLooper() == vg9Var.getLooper()) {
            vg9Var.removeMessages(1);
            synchronized (sgdVar.r) {
                sgdVar.h = true;
                ArrayList arrayList = sgdVar.b;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = sgdVar.f;
                int i2 = atomicInteger.get();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    n55 n55Var = (n55) obj;
                    if (!sgdVar.e || atomicInteger.get() != i2) {
                        break;
                    } else if (arrayList.contains(n55Var)) {
                        n55Var.onConnectionSuspended(i);
                    }
                }
                sgdVar.c.clear();
                sgdVar.h = false;
            }
            sgdVar.e = false;
            sgdVar.f.incrementAndGet();
            if (i == 2) {
                i();
                return;
            }
            return;
        }
        xpb.d("onUnintentionalDisconnection must only be called on the Handler thread");
    }
}
