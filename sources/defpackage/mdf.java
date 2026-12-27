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
public final class mdf extends ac5 implements ydf {
    public t0c H;
    public final pu I;
    public Set J;
    public final tl4 K;
    public final pu L;
    public final f46 M;
    public final hk3 N;
    public final ArrayList O;
    public Integer P;
    public final sa7 Q;
    public final ReentrantLock b;
    public final dff c;
    public zdf d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final kdf x;
    public final wb5 y;

    public mdf(Context context, ReentrantLock reentrantLock, Looper looper, tl4 tl4Var, pu puVar, ArrayList arrayList, ArrayList arrayList2, pu puVar2, int i, ArrayList arrayList3) {
        wb5 wb5Var = wb5.e;
        f46 f46Var = nef.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.J = new HashSet();
        this.N = new hk3((byte) 19);
        this.P = null;
        qs8 qs8Var = new qs8(this, (byte) 27);
        this.f = context;
        this.b = reentrantLock;
        this.c = new dff(looper, qs8Var);
        this.h = looper;
        int i2 = 0;
        this.x = new kdf(this, looper, (byte) 0);
        this.y = wb5Var;
        this.e = -1;
        this.L = puVar;
        this.I = puVar2;
        this.O = arrayList3;
        this.Q = new sa7((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            yb5 yb5Var = (yb5) obj;
            dff dffVar = this.c;
            dffVar.getClass();
            g4h.h(yb5Var);
            synchronized (dffVar.r) {
                ArrayList arrayList4 = dffVar.b;
                if (arrayList4.contains(yb5Var)) {
                    String valueOf = String.valueOf(yb5Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(yb5Var);
                }
            }
            if (dffVar.a.Y0()) {
                lq9 lq9Var = dffVar.n;
                lq9Var.sendMessage(lq9Var.obtainMessage(1, yb5Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((zb5) obj2);
        }
        this.K = tl4Var;
        this.M = f46Var;
    }

    public static int g(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            sb5 sb5Var = (sb5) it.next();
            z2 |= sb5Var.w();
            z3 |= sb5Var instanceof dgf;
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
    public final void M(android.os.Bundle r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mdf.M(android.os.Bundle):void");
    }

    @Override
    public final boolean a(zff zffVar) {
        zdf zdfVar = this.d;
        if (zdfVar != null && zdfVar.c(zffVar)) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        zdf zdfVar = this.d;
        if (zdfVar != null) {
            zdfVar.f();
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
                g4h.j("Sign-in mode should have been set explicitly by auto-manage.", z);
            } else if (num == null) {
                this.P = Integer.valueOf(g(this.I.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.P;
            g4h.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue != 3 && intValue != 1) {
                if (intValue != 2) {
                    i2 = intValue;
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i2);
                    g4h.a(sb.toString(), z2);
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
            g4h.a(sb2.toString(), z2);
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
            this.Q.M();
            zdf zdfVar = this.d;
            if (zdfVar != null) {
                zdfVar.d();
            }
            Set<al6> set = (Set) this.N.b;
            for (al6 al6Var : set) {
                al6Var.b = null;
            }
            set.clear();
            LinkedList<cj0> linkedList = this.n;
            for (cj0 cj0Var : linkedList) {
                cj0Var.g.set(null);
                cj0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                f();
                dff dffVar = this.c;
                dffVar.e = false;
                dffVar.f.incrementAndGet();
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    @Override
    public final void e(nx2 nx2Var) {
        boolean z;
        wb5 wb5Var = this.y;
        Context context = this.f;
        int i = nx2Var.b;
        wb5Var.getClass();
        int i2 = rc5.e;
        if (i == 18) {
            z = true;
        } else if (i == 1) {
            z = rc5.d(context);
        } else {
            z = false;
        }
        if (!z) {
            f();
        }
        if (!this.r) {
            dff dffVar = this.c;
            lq9 lq9Var = dffVar.n;
            if (Looper.myLooper() == lq9Var.getLooper()) {
                lq9Var.removeMessages(1);
                synchronized (dffVar.r) {
                    ArrayList arrayList = dffVar.d;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    AtomicInteger atomicInteger = dffVar.f;
                    int i3 = atomicInteger.get();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        zb5 zb5Var = (zb5) obj;
                        if (!dffVar.e || atomicInteger.get() != i3) {
                            break;
                        } else if (arrayList.contains(zb5Var)) {
                            zb5Var.onConnectionFailed(nx2Var);
                        }
                    }
                }
                dffVar.e = false;
                dffVar.f.incrementAndGet();
                return;
            }
            dld.b("onConnectionFailure must only be called on the Handler thread");
        }
    }

    public final boolean f() {
        if (!this.r) {
            return false;
        }
        this.r = false;
        kdf kdfVar = this.x;
        kdfVar.removeMessages(2);
        kdfVar.removeMessages(1);
        t0c t0cVar = this.H;
        if (t0cVar != null) {
            t0cVar.b();
            this.H = null;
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
        pu puVar = this.I;
        Iterator it = ((iu) puVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            sb5 sb5Var = (sb5) it.next();
            z |= sb5Var.w();
            z2 |= sb5Var instanceof dgf;
        }
        int intValue2 = this.P.intValue();
        ArrayList arrayList = this.O;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 != 1) {
            if (intValue2 == 2 && z) {
                ?? x4bVar = new x4b(0);
                ?? x4bVar2 = new x4b(0);
                Iterator it2 = ((lu) puVar.entrySet()).iterator();
                sb5 sb5Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    sb5 sb5Var3 = (sb5) entry.getValue();
                    sb5 sb5Var4 = sb5Var3;
                    sb5Var4.getClass();
                    if (true == (sb5Var4 instanceof dgf)) {
                        sb5Var2 = sb5Var3;
                    }
                    if (sb5Var3.w()) {
                        x4bVar.put((xp) entry.getKey(), sb5Var3);
                    } else {
                        x4bVar2.put((xp) entry.getKey(), sb5Var3);
                    }
                }
                g4h.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !x4bVar.isEmpty());
                ?? x4bVar3 = new x4b(0);
                ?? x4bVar4 = new x4b(0);
                pu puVar2 = this.L;
                Iterator it3 = ((nu) puVar2.keySet()).iterator();
                while (it3.hasNext()) {
                    zp zpVar = (zp) it3.next();
                    xp xpVar = zpVar.b;
                    if (x4bVar.containsKey(xpVar)) {
                        x4bVar3.put(zpVar, (Boolean) puVar2.get(zpVar));
                    } else if (x4bVar2.containsKey(xpVar)) {
                        x4bVar4.put(zpVar, (Boolean) puVar2.get(zpVar));
                    } else {
                        dld.b("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                        return;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    iff iffVar = (iff) arrayList.get(i2);
                    zp zpVar2 = iffVar.a;
                    if (x4bVar3.containsKey(zpVar2)) {
                        arrayList2.add(iffVar);
                    } else if (x4bVar4.containsKey(zpVar2)) {
                        arrayList3.add(iffVar);
                    } else {
                        dld.b("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                        return;
                    }
                }
                this.d = new mff(this.f, this, reentrantLock2, this.h, this.y, x4bVar, x4bVar2, this.K, this.M, sb5Var2, arrayList2, arrayList3, x4bVar3, x4bVar4);
                return;
            }
            reentrantLock = reentrantLock2;
        } else {
            reentrantLock = reentrantLock2;
            if (z) {
                if (!z2) {
                    puVar = puVar;
                } else {
                    dld.b("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
            } else {
                dld.b("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            }
        }
        this.d = new rdf(this.f, this, reentrantLock, this.h, this.y, puVar, this.K, this.L, this.M, arrayList, this);
    }

    public final void j() {
        this.c.e = true;
        zdf zdfVar = this.d;
        g4h.h(zdfVar);
        zdfVar.a();
    }

    @Override
    public final void s(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.H == null) {
                    try {
                        wb5 wb5Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        ldf ldfVar = new ldf(this);
                        wb5Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        t0c t0cVar = new t0c(ldfVar);
                        te.w(applicationContext, t0cVar, intentFilter, 2);
                        t0cVar.b = applicationContext;
                        if (!rc5.d(applicationContext)) {
                            ldfVar.a();
                            t0cVar.b();
                            t0cVar = null;
                        }
                        this.H = t0cVar;
                    } catch (SecurityException unused) {
                    }
                }
                kdf kdfVar = this.x;
                kdfVar.sendMessageDelayed(kdfVar.obtainMessage(1), this.s);
                kdfVar.sendMessageDelayed(kdfVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.Q.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(sa7.f);
        }
        dff dffVar = this.c;
        lq9 lq9Var = dffVar.n;
        if (Looper.myLooper() == lq9Var.getLooper()) {
            lq9Var.removeMessages(1);
            synchronized (dffVar.r) {
                dffVar.h = true;
                ArrayList arrayList = dffVar.b;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = dffVar.f;
                int i2 = atomicInteger.get();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    yb5 yb5Var = (yb5) obj;
                    if (!dffVar.e || atomicInteger.get() != i2) {
                        break;
                    } else if (arrayList.contains(yb5Var)) {
                        yb5Var.onConnectionSuspended(i);
                    }
                }
                dffVar.c.clear();
                dffVar.h = false;
            }
            dffVar.e = false;
            dffVar.f.incrementAndGet();
            if (i == 2) {
                j();
                return;
            }
            return;
        }
        dld.b("onUnintentionalDisconnection must only be called on the Handler thread");
    }
}
