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
public final class jed extends f45 implements ved {
    public znb E;
    public final ct F;
    public Set G;
    public final jg4 H;
    public final ct I;
    public final vv5 J;
    public final ap3 K;
    public final ArrayList L;
    public Integer M;
    public final y17 N;
    public final ReentrantLock b;
    public final agd c;
    public wed d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final hed x;
    public final b45 y;

    public jed(Context context, ReentrantLock reentrantLock, Looper looper, jg4 jg4Var, ct ctVar, ArrayList arrayList, ArrayList arrayList2, ct ctVar2, int i, ArrayList arrayList3) {
        b45 b45Var = b45.e;
        vv5 vv5Var = kfd.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new ap3((byte) 15);
        this.M = null;
        mc9 mc9Var = new mc9(this, (byte) 22);
        this.f = context;
        this.b = reentrantLock;
        this.c = new agd(looper, mc9Var);
        this.h = looper;
        int i2 = 0;
        this.x = new hed(this, looper, (byte) 0);
        this.y = b45Var;
        this.e = -1;
        this.I = ctVar;
        this.F = ctVar2;
        this.L = arrayList3;
        this.N = new y17((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            d45 d45Var = (d45) obj;
            agd agdVar = this.c;
            agdVar.getClass();
            n4f.h(d45Var);
            synchronized (agdVar.r) {
                ArrayList arrayList4 = agdVar.b;
                if (arrayList4.contains(d45Var)) {
                    String valueOf = String.valueOf(d45Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(d45Var);
                }
            }
            if (agdVar.a.m()) {
                qf9 qf9Var = agdVar.n;
                qf9Var.sendMessage(qf9Var.obtainMessage(1, d45Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((e45) obj2);
        }
        this.H = jg4Var;
        this.J = vv5Var;
    }

    public static int f(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            w35 w35Var = (w35) it.next();
            z2 |= w35Var.w();
            z3 |= w35Var instanceof xgd;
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
    public final void A0(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.E == null) {
                    try {
                        b45 b45Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        ied iedVar = new ied(this);
                        b45Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        znb znbVar = new znb(iedVar);
                        es.n(applicationContext, znbVar, intentFilter, 2);
                        znbVar.b = applicationContext;
                        if (!v45.d(applicationContext)) {
                            iedVar.a();
                            znbVar.b();
                            znbVar = null;
                        }
                        this.E = znbVar;
                    } catch (SecurityException unused) {
                    }
                }
                hed hedVar = this.x;
                hedVar.sendMessageDelayed(hedVar.obtainMessage(1), this.s);
                hedVar.sendMessageDelayed(hedVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(y17.f);
        }
        agd agdVar = this.c;
        qf9 qf9Var = agdVar.n;
        if (Looper.myLooper() == qf9Var.getLooper()) {
            qf9Var.removeMessages(1);
            synchronized (agdVar.r) {
                agdVar.h = true;
                ArrayList arrayList = agdVar.b;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = agdVar.f;
                int i2 = atomicInteger.get();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    d45 d45Var = (d45) obj;
                    if (!agdVar.e || atomicInteger.get() != i2) {
                        break;
                    } else if (arrayList.contains(d45Var)) {
                        d45Var.onConnectionSuspended(i);
                    }
                }
                agdVar.c.clear();
                agdVar.h = false;
            }
            agdVar.e = false;
            agdVar.f.incrementAndGet();
            if (i == 2) {
                i();
                return;
            }
            return;
        }
        xob.c("onUnintentionalDisconnection must only be called on the Handler thread");
    }

    @Override
    public final boolean a(tgd tgdVar) {
        wed wedVar = this.d;
        if (wedVar != null && wedVar.b(tgdVar)) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        wed wedVar = this.d;
        if (wedVar != null) {
            wedVar.f();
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
                n4f.j("Sign-in mode should have been set explicitly by auto-manage.", z);
            } else if (num == null) {
                this.M = Integer.valueOf(f(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            n4f.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue != 3 && intValue != 1) {
                if (intValue != 2) {
                    i2 = intValue;
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i2);
                    n4f.a(sb.toString(), z2);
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
            n4f.a(sb2.toString(), z2);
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
            this.N.Y();
            wed wedVar = this.d;
            if (wedVar != null) {
                wedVar.d();
            }
            Set<jc6> set = (Set) this.K.a;
            for (jc6 jc6Var : set) {
                jc6Var.b = null;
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
                agd agdVar = this.c;
                agdVar.e = false;
                agdVar.f.incrementAndGet();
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
        hed hedVar = this.x;
        hedVar.removeMessages(2);
        hedVar.removeMessages(1);
        znb znbVar = this.E;
        if (znbVar != null) {
            znbVar.b();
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
        ct ctVar = this.F;
        Iterator it = ((ws) ctVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            w35 w35Var = (w35) it.next();
            z |= w35Var.w();
            z2 |= w35Var instanceof xgd;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 != 1) {
            if (intValue2 == 2 && z) {
                ?? xsaVar = new xsa(0);
                ?? xsaVar2 = new xsa(0);
                Iterator it2 = ((ys) ctVar.entrySet()).iterator();
                w35 w35Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    w35 w35Var3 = (w35) entry.getValue();
                    w35 w35Var4 = w35Var3;
                    w35Var4.getClass();
                    if (true == (w35Var4 instanceof xgd)) {
                        w35Var2 = w35Var3;
                    }
                    if (w35Var3.w()) {
                        xsaVar.put((lo) entry.getKey(), w35Var3);
                    } else {
                        xsaVar2.put((lo) entry.getKey(), w35Var3);
                    }
                }
                n4f.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !xsaVar.isEmpty());
                ?? xsaVar3 = new xsa(0);
                ?? xsaVar4 = new xsa(0);
                ct ctVar2 = this.I;
                Iterator it3 = ((at) ctVar2.keySet()).iterator();
                while (it3.hasNext()) {
                    no noVar = (no) it3.next();
                    lo loVar = noVar.b;
                    if (xsaVar.containsKey(loVar)) {
                        xsaVar3.put(noVar, (Boolean) ctVar2.get(noVar));
                    } else if (xsaVar2.containsKey(loVar)) {
                        xsaVar4.put(noVar, (Boolean) ctVar2.get(noVar));
                    } else {
                        xob.c("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                        return;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    fgd fgdVar = (fgd) arrayList.get(i2);
                    no noVar2 = fgdVar.a;
                    if (xsaVar3.containsKey(noVar2)) {
                        arrayList2.add(fgdVar);
                    } else if (xsaVar4.containsKey(noVar2)) {
                        arrayList3.add(fgdVar);
                    } else {
                        xob.c("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                        return;
                    }
                }
                this.d = new igd(this.f, this, reentrantLock2, this.h, this.y, xsaVar, xsaVar2, this.H, this.J, w35Var2, arrayList2, arrayList3, xsaVar3, xsaVar4);
                return;
            }
            reentrantLock = reentrantLock2;
        } else {
            reentrantLock = reentrantLock2;
            if (z) {
                if (!z2) {
                    ctVar = ctVar;
                } else {
                    xob.c("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
            } else {
                xob.c("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            }
        }
        this.d = new oed(this.f, this, reentrantLock, this.h, this.y, ctVar, this.H, this.I, this.J, arrayList, this);
    }

    @Override
    public final void h1(android.os.Bundle r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jed.h1(android.os.Bundle):void");
    }

    public final void i() {
        this.c.e = true;
        wed wedVar = this.d;
        n4f.h(wedVar);
        wedVar.a();
    }

    @Override
    public final void w(su2 su2Var) {
        boolean z;
        b45 b45Var = this.y;
        Context context = this.f;
        int i = su2Var.b;
        b45Var.getClass();
        int i2 = v45.e;
        if (i == 18) {
            z = true;
        } else if (i == 1) {
            z = v45.d(context);
        } else {
            z = false;
        }
        if (!z) {
            e();
        }
        if (!this.r) {
            agd agdVar = this.c;
            qf9 qf9Var = agdVar.n;
            if (Looper.myLooper() == qf9Var.getLooper()) {
                qf9Var.removeMessages(1);
                synchronized (agdVar.r) {
                    ArrayList arrayList = agdVar.d;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    AtomicInteger atomicInteger = agdVar.f;
                    int i3 = atomicInteger.get();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        e45 e45Var = (e45) obj;
                        if (!agdVar.e || atomicInteger.get() != i3) {
                            break;
                        } else if (arrayList.contains(e45Var)) {
                            e45Var.onConnectionFailed(su2Var);
                        }
                    }
                }
                agdVar.e = false;
                agdVar.f.incrementAndGet();
                return;
            }
            xob.c("onConnectionFailure must only be called on the Handler thread");
        }
    }
}
