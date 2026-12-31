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
public final class gfg extends e55 implements sfg {
    public sjb H;
    public final cu I;
    public Set J;
    public final xf4 K;
    public final cu L;
    public final iv5 M;
    public final bn3 N;
    public final ArrayList O;
    public Integer P;
    public final e17 Q;
    public final ReentrantLock b;
    public final ygg c;
    public tfg d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final efg x;
    public final a55 y;

    public gfg(Context context, ReentrantLock reentrantLock, Looper looper, xf4 xf4Var, cu cuVar, ArrayList arrayList, ArrayList arrayList2, cu cuVar2, int i, ArrayList arrayList3) {
        a55 a55Var = a55.e;
        iv5 iv5Var = igg.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.J = new HashSet();
        this.N = new bn3((byte) 16);
        this.P = null;
        m59 m59Var = new m59(this, (byte) 27);
        this.f = context;
        this.b = reentrantLock;
        this.c = new ygg(looper, m59Var);
        this.h = looper;
        int i2 = 0;
        this.x = new efg(this, looper, (byte) 0);
        this.y = a55Var;
        this.e = -1;
        this.L = cuVar;
        this.I = cuVar2;
        this.O = arrayList3;
        this.Q = new e17((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            c55 c55Var = (c55) obj;
            ygg yggVar = this.c;
            yggVar.getClass();
            z6i.h(c55Var);
            synchronized (yggVar.r) {
                ArrayList arrayList4 = yggVar.b;
                if (arrayList4.contains(c55Var)) {
                    String valueOf = String.valueOf(c55Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(c55Var);
                }
            }
            if (yggVar.a.K()) {
                od9 od9Var = yggVar.n;
                od9Var.sendMessage(od9Var.obtainMessage(1, c55Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((d55) obj2);
        }
        this.K = xf4Var;
        this.M = iv5Var;
    }

    public static int f(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            w45 w45Var = (w45) it.next();
            z2 |= w45Var.w();
            z3 |= w45Var instanceof uhg;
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
    public final void Z(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.H == null) {
                    try {
                        a55 a55Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        ffg ffgVar = new ffg(this);
                        a55Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        sjb sjbVar = new sjb(ffgVar);
                        re.w(applicationContext, sjbVar, intentFilter, 2);
                        sjbVar.b = applicationContext;
                        if (!u55.d(applicationContext)) {
                            ffgVar.a();
                            sjbVar.b();
                            sjbVar = null;
                        }
                        this.H = sjbVar;
                    } catch (SecurityException unused) {
                    }
                }
                efg efgVar = this.x;
                efgVar.sendMessageDelayed(efgVar.obtainMessage(1), this.s);
                efgVar.sendMessageDelayed(efgVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.Q.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(e17.f);
        }
        ygg yggVar = this.c;
        od9 od9Var = yggVar.n;
        if (Looper.myLooper() == od9Var.getLooper()) {
            od9Var.removeMessages(1);
            synchronized (yggVar.r) {
                yggVar.h = true;
                ArrayList arrayList = yggVar.b;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = yggVar.f;
                int i2 = atomicInteger.get();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    c55 c55Var = (c55) obj;
                    if (!yggVar.e || atomicInteger.get() != i2) {
                        break;
                    } else if (arrayList.contains(c55Var)) {
                        c55Var.onConnectionSuspended(i);
                    }
                }
                yggVar.c.clear();
                yggVar.h = false;
            }
            yggVar.e = false;
            yggVar.f.incrementAndGet();
            if (i == 2) {
                i();
                return;
            }
            return;
        }
        une.b("onUnintentionalDisconnection must only be called on the Handler thread");
    }

    @Override
    public final boolean a(qhg qhgVar) {
        tfg tfgVar = this.d;
        if (tfgVar != null && tfgVar.a(qhgVar)) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        tfg tfgVar = this.d;
        if (tfgVar != null) {
            tfgVar.f();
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
                z6i.j("Sign-in mode should have been set explicitly by auto-manage.", z);
            } else if (num == null) {
                this.P = Integer.valueOf(f(this.I.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.P;
            z6i.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue != 3 && intValue != 1) {
                if (intValue != 2) {
                    i2 = intValue;
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i2);
                    z6i.a(sb.toString(), z2);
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
            z6i.a(sb2.toString(), z2);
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
            this.Q.H();
            tfg tfgVar = this.d;
            if (tfgVar != null) {
                tfgVar.b();
            }
            Set<lb6> set = (Set) this.N.b;
            for (lb6 lb6Var : set) {
                lb6Var.b = null;
            }
            set.clear();
            LinkedList<di0> linkedList = this.n;
            for (di0 di0Var : linkedList) {
                di0Var.g.set(null);
                di0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                ygg yggVar = this.c;
                yggVar.e = false;
                yggVar.f.incrementAndGet();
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
        efg efgVar = this.x;
        efgVar.removeMessages(2);
        efgVar.removeMessages(1);
        sjb sjbVar = this.H;
        if (sjbVar != null) {
            sjbVar.b();
            this.H = null;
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
        cu cuVar = this.I;
        Iterator it = ((vt) cuVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            w45 w45Var = (w45) it.next();
            z |= w45Var.w();
            z2 |= w45Var instanceof uhg;
        }
        int intValue2 = this.P.intValue();
        ArrayList arrayList = this.O;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 != 1) {
            if (intValue2 == 2 && z) {
                ?? zoaVar = new zoa(0);
                ?? zoaVar2 = new zoa(0);
                Iterator it2 = ((yt) cuVar.entrySet()).iterator();
                w45 w45Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    w45 w45Var3 = (w45) entry.getValue();
                    w45 w45Var4 = w45Var3;
                    w45Var4.getClass();
                    if (true == (w45Var4 instanceof uhg)) {
                        w45Var2 = w45Var3;
                    }
                    if (w45Var3.w()) {
                        zoaVar.put((mp) entry.getKey(), w45Var3);
                    } else {
                        zoaVar2.put((mp) entry.getKey(), w45Var3);
                    }
                }
                z6i.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !zoaVar.isEmpty());
                ?? zoaVar3 = new zoa(0);
                ?? zoaVar4 = new zoa(0);
                cu cuVar2 = this.L;
                Iterator it3 = ((au) cuVar2.keySet()).iterator();
                while (it3.hasNext()) {
                    op opVar = (op) it3.next();
                    mp mpVar = opVar.b;
                    if (zoaVar.containsKey(mpVar)) {
                        zoaVar3.put(opVar, (Boolean) cuVar2.get(opVar));
                    } else if (zoaVar2.containsKey(mpVar)) {
                        zoaVar4.put(opVar, (Boolean) cuVar2.get(opVar));
                    } else {
                        une.b("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                        return;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    chg chgVar = (chg) arrayList.get(i2);
                    op opVar2 = chgVar.a;
                    if (zoaVar3.containsKey(opVar2)) {
                        arrayList2.add(chgVar);
                    } else if (zoaVar4.containsKey(opVar2)) {
                        arrayList3.add(chgVar);
                    } else {
                        une.b("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                        return;
                    }
                }
                this.d = new fhg(this.f, this, reentrantLock2, this.h, this.y, zoaVar, zoaVar2, this.K, this.M, w45Var2, arrayList2, arrayList3, zoaVar3, zoaVar4);
                return;
            }
            reentrantLock = reentrantLock2;
        } else {
            reentrantLock = reentrantLock2;
            if (z) {
                if (!z2) {
                    cuVar = cuVar;
                } else {
                    une.b("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
            } else {
                une.b("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            }
        }
        this.d = new lfg(this.f, this, reentrantLock, this.h, this.y, cuVar, this.K, this.L, this.M, arrayList, this);
    }

    public final void i() {
        this.c.e = true;
        tfg tfgVar = this.d;
        z6i.h(tfgVar);
        tfgVar.d();
    }

    @Override
    public final void j(gt2 gt2Var) {
        boolean z;
        a55 a55Var = this.y;
        Context context = this.f;
        int i = gt2Var.b;
        a55Var.getClass();
        int i2 = u55.e;
        if (i == 18) {
            z = true;
        } else if (i == 1) {
            z = u55.d(context);
        } else {
            z = false;
        }
        if (!z) {
            e();
        }
        if (!this.r) {
            ygg yggVar = this.c;
            od9 od9Var = yggVar.n;
            if (Looper.myLooper() == od9Var.getLooper()) {
                od9Var.removeMessages(1);
                synchronized (yggVar.r) {
                    ArrayList arrayList = yggVar.d;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    AtomicInteger atomicInteger = yggVar.f;
                    int i3 = atomicInteger.get();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        d55 d55Var = (d55) obj;
                        if (!yggVar.e || atomicInteger.get() != i3) {
                            break;
                        } else if (arrayList.contains(d55Var)) {
                            d55Var.onConnectionFailed(gt2Var);
                        }
                    }
                }
                yggVar.e = false;
                yggVar.f.incrementAndGet();
                return;
            }
            une.b("onConnectionFailure must only be called on the Handler thread");
        }
    }

    @Override
    public final void p0(android.os.Bundle r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gfg.p0(android.os.Bundle):void");
    }
}
