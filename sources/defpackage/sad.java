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
public final class sad extends d25 implements ebd {
    public nkb E;
    public final ps F;
    public Set G;
    public final ie4 H;
    public final ps I;
    public final ut5 J;
    public final h44 K;
    public final ArrayList L;
    public Integer M;
    public final vz6 N;
    public final ReentrantLock b;
    public final jcd c;
    public fbd d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final qad x;
    public final z15 y;

    public sad(Context context, ReentrantLock reentrantLock, Looper looper, ie4 ie4Var, ps psVar, ArrayList arrayList, ArrayList arrayList2, ps psVar2, int i, ArrayList arrayList3) {
        z15 z15Var = z15.e;
        ut5 ut5Var = tbd.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new h44((byte) 14);
        this.M = null;
        du8 du8Var = new du8(this, (byte) 25);
        this.f = context;
        this.b = reentrantLock;
        this.c = new jcd(looper, du8Var);
        this.h = looper;
        int i2 = 0;
        this.x = new qad(this, looper, (byte) 0);
        this.y = z15Var;
        this.e = -1;
        this.I = psVar;
        this.F = psVar2;
        this.L = arrayList3;
        this.N = new vz6((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            b25 b25Var = (b25) obj;
            jcd jcdVar = this.c;
            jcdVar.getClass();
            r0f.h(b25Var);
            synchronized (jcdVar.r) {
                ArrayList arrayList4 = jcdVar.b;
                if (arrayList4.contains(b25Var)) {
                    String valueOf = String.valueOf(b25Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(b25Var);
                }
            }
            if (jcdVar.a.l()) {
                qc9 qc9Var = jcdVar.n;
                qc9Var.sendMessage(qc9Var.obtainMessage(1, b25Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((c25) obj2);
        }
        this.H = ie4Var;
        this.J = ut5Var;
    }

    public static int f(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            v15 v15Var = (v15) it.next();
            z2 |= v15Var.w();
            z3 |= v15Var instanceof gdd;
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
    public final boolean a(cdd cddVar) {
        fbd fbdVar = this.d;
        if (fbdVar != null && fbdVar.b(cddVar)) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        fbd fbdVar = this.d;
        if (fbdVar != null) {
            fbdVar.f();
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
                r0f.j("Sign-in mode should have been set explicitly by auto-manage.", z);
            } else if (num == null) {
                this.M = Integer.valueOf(f(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            r0f.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue != 3 && intValue != 1) {
                if (intValue != 2) {
                    i2 = intValue;
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i2);
                    r0f.a(sb.toString(), z2);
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
            r0f.a(sb2.toString(), z2);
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
            this.N.R();
            fbd fbdVar = this.d;
            if (fbdVar != null) {
                fbdVar.d();
            }
            Set<ga6> set = (Set) this.K.b;
            for (ga6 ga6Var : set) {
                ga6Var.b = null;
            }
            set.clear();
            LinkedList<jg0> linkedList = this.n;
            for (jg0 jg0Var : linkedList) {
                jg0Var.g.set(null);
                jg0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                jcd jcdVar = this.c;
                jcdVar.e = false;
                jcdVar.f.incrementAndGet();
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
        qad qadVar = this.x;
        qadVar.removeMessages(2);
        qadVar.removeMessages(1);
        nkb nkbVar = this.E;
        if (nkbVar != null) {
            nkbVar.b();
            this.E = null;
        }
        return true;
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

    @Override
    public final void g1(android.os.Bundle r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sad.g1(android.os.Bundle):void");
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
        ps psVar = this.F;
        Iterator it = ((js) psVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            v15 v15Var = (v15) it.next();
            z |= v15Var.w();
            z2 |= v15Var instanceof gdd;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 != 1) {
            if (intValue2 == 2 && z) {
                ?? npaVar = new npa(0);
                ?? npaVar2 = new npa(0);
                Iterator it2 = ((ls) psVar.entrySet()).iterator();
                v15 v15Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    v15 v15Var3 = (v15) entry.getValue();
                    v15 v15Var4 = v15Var3;
                    v15Var4.getClass();
                    if (true == (v15Var4 instanceof gdd)) {
                        v15Var2 = v15Var3;
                    }
                    if (v15Var3.w()) {
                        npaVar.put((xn) entry.getKey(), v15Var3);
                    } else {
                        npaVar2.put((xn) entry.getKey(), v15Var3);
                    }
                }
                r0f.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !npaVar.isEmpty());
                ?? npaVar3 = new npa(0);
                ?? npaVar4 = new npa(0);
                ps psVar2 = this.I;
                Iterator it3 = ((ns) psVar2.keySet()).iterator();
                while (it3.hasNext()) {
                    zn znVar = (zn) it3.next();
                    xn xnVar = znVar.b;
                    if (npaVar.containsKey(xnVar)) {
                        npaVar3.put(znVar, (Boolean) psVar2.get(znVar));
                    } else if (npaVar2.containsKey(xnVar)) {
                        npaVar4.put(znVar, (Boolean) psVar2.get(znVar));
                    } else {
                        llb.g("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                        return;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ncd ncdVar = (ncd) arrayList.get(i2);
                    zn znVar2 = ncdVar.a;
                    if (npaVar3.containsKey(znVar2)) {
                        arrayList2.add(ncdVar);
                    } else if (npaVar4.containsKey(znVar2)) {
                        arrayList3.add(ncdVar);
                    } else {
                        llb.g("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                        return;
                    }
                }
                this.d = new qcd(this.f, this, reentrantLock2, this.h, this.y, npaVar, npaVar2, this.H, this.J, v15Var2, arrayList2, arrayList3, npaVar3, npaVar4);
                return;
            }
            reentrantLock = reentrantLock2;
        } else {
            reentrantLock = reentrantLock2;
            if (z) {
                if (!z2) {
                    psVar = psVar;
                } else {
                    llb.g("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
            } else {
                llb.g("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            }
        }
        this.d = new xad(this.f, this, reentrantLock, this.h, this.y, psVar, this.H, this.I, this.J, arrayList, this);
    }

    public final void i() {
        this.c.e = true;
        fbd fbdVar = this.d;
        r0f.h(fbdVar);
        fbdVar.a();
    }

    @Override
    public final void v(gt2 gt2Var) {
        boolean z;
        z15 z15Var = this.y;
        Context context = this.f;
        int i = gt2Var.b;
        z15Var.getClass();
        int i2 = u25.e;
        if (i == 18) {
            z = true;
        } else if (i == 1) {
            z = u25.d(context);
        } else {
            z = false;
        }
        if (!z) {
            e();
        }
        if (!this.r) {
            jcd jcdVar = this.c;
            qc9 qc9Var = jcdVar.n;
            if (Looper.myLooper() == qc9Var.getLooper()) {
                qc9Var.removeMessages(1);
                synchronized (jcdVar.r) {
                    ArrayList arrayList = jcdVar.d;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    AtomicInteger atomicInteger = jcdVar.f;
                    int i3 = atomicInteger.get();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        c25 c25Var = (c25) obj;
                        if (!jcdVar.e || atomicInteger.get() != i3) {
                            break;
                        } else if (arrayList.contains(c25Var)) {
                            c25Var.onConnectionFailed(gt2Var);
                        }
                    }
                }
                jcdVar.e = false;
                jcdVar.f.incrementAndGet();
                return;
            }
            llb.g("onConnectionFailure must only be called on the Handler thread");
        }
    }

    @Override
    public final void z0(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.E == null) {
                    try {
                        z15 z15Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        rad radVar = new rad(this);
                        z15Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        nkb nkbVar = new nkb(radVar);
                        rr.n(applicationContext, nkbVar, intentFilter);
                        nkbVar.b = applicationContext;
                        if (!u25.d(applicationContext)) {
                            radVar.a();
                            nkbVar.b();
                            nkbVar = null;
                        }
                        this.E = nkbVar;
                    } catch (SecurityException unused) {
                    }
                }
                qad qadVar = this.x;
                qadVar.sendMessageDelayed(qadVar.obtainMessage(1), this.s);
                qadVar.sendMessageDelayed(qadVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(vz6.f);
        }
        jcd jcdVar = this.c;
        qc9 qc9Var = jcdVar.n;
        if (Looper.myLooper() == qc9Var.getLooper()) {
            qc9Var.removeMessages(1);
            synchronized (jcdVar.r) {
                jcdVar.h = true;
                ArrayList arrayList = jcdVar.b;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = jcdVar.f;
                int i2 = atomicInteger.get();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    b25 b25Var = (b25) obj;
                    if (!jcdVar.e || atomicInteger.get() != i2) {
                        break;
                    } else if (arrayList.contains(b25Var)) {
                        b25Var.onConnectionSuspended(i);
                    }
                }
                jcdVar.c.clear();
                jcdVar.h = false;
            }
            jcdVar.e = false;
            jcdVar.f.incrementAndGet();
            if (i == 2) {
                i();
                return;
            }
            return;
        }
        llb.g("onUnintentionalDisconnection must only be called on the Handler thread");
    }
}
