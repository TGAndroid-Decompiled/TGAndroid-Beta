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
public final class vbd extends c35 implements hcd {
    public slb E;
    public final os F;
    public Set G;
    public final ef4 H;
    public final os I;
    public final su5 J;
    public final fo3 K;
    public final ArrayList L;
    public Integer M;
    public final u07 N;
    public final ReentrantLock b;
    public final mdd c;
    public icd d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final tbd x;
    public final y25 y;

    public vbd(Context context, ReentrantLock reentrantLock, Looper looper, ef4 ef4Var, os osVar, ArrayList arrayList, ArrayList arrayList2, os osVar2, int i, ArrayList arrayList3) {
        y25 y25Var = y25.e;
        su5 su5Var = wcd.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new fo3((byte) 15);
        this.M = null;
        wm8 wm8Var = new wm8(this, (byte) 27);
        this.f = context;
        this.b = reentrantLock;
        this.c = new mdd(looper, wm8Var);
        this.h = looper;
        int i2 = 0;
        this.x = new tbd(this, looper, (byte) 0);
        this.y = y25Var;
        this.e = -1;
        this.I = osVar;
        this.F = osVar2;
        this.L = arrayList3;
        this.N = new u07((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            a35 a35Var = (a35) obj;
            mdd mddVar = this.c;
            mddVar.getClass();
            w1f.h(a35Var);
            synchronized (mddVar.r) {
                ArrayList arrayList4 = mddVar.b;
                if (arrayList4.contains(a35Var)) {
                    String valueOf = String.valueOf(a35Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(a35Var);
                }
            }
            if (mddVar.a.t()) {
                ud9 ud9Var = mddVar.n;
                ud9Var.sendMessage(ud9Var.obtainMessage(1, a35Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((b35) obj2);
        }
        this.H = ef4Var;
        this.J = su5Var;
    }

    public static int f(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            t25 t25Var = (t25) it.next();
            z2 |= t25Var.w();
            z3 |= t25Var instanceof ied;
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
    public final void C0(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.E == null) {
                    try {
                        y25 y25Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        ubd ubdVar = new ubd(this);
                        y25Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        slb slbVar = new slb(ubdVar);
                        qr.n(applicationContext, slbVar, intentFilter);
                        slbVar.b = applicationContext;
                        if (!s35.d(applicationContext)) {
                            ubdVar.a();
                            slbVar.b();
                            slbVar = null;
                        }
                        this.E = slbVar;
                    } catch (SecurityException unused) {
                    }
                }
                tbd tbdVar = this.x;
                tbdVar.sendMessageDelayed(tbdVar.obtainMessage(1), this.s);
                tbdVar.sendMessageDelayed(tbdVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(u07.f);
        }
        mdd mddVar = this.c;
        ud9 ud9Var = mddVar.n;
        if (Looper.myLooper() == ud9Var.getLooper()) {
            ud9Var.removeMessages(1);
            synchronized (mddVar.r) {
                mddVar.h = true;
                ArrayList arrayList = mddVar.b;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = mddVar.f;
                int i2 = atomicInteger.get();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    a35 a35Var = (a35) obj;
                    if (!mddVar.e || atomicInteger.get() != i2) {
                        break;
                    } else if (arrayList.contains(a35Var)) {
                        a35Var.onConnectionSuspended(i);
                    }
                }
                mddVar.c.clear();
                mddVar.h = false;
            }
            mddVar.e = false;
            mddVar.f.incrementAndGet();
            if (i == 2) {
                i();
                return;
            }
            return;
        }
        qmb.g("onUnintentionalDisconnection must only be called on the Handler thread");
    }

    @Override
    public final boolean a(eed eedVar) {
        icd icdVar = this.d;
        if (icdVar != null && icdVar.b(eedVar)) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        icd icdVar = this.d;
        if (icdVar != null) {
            icdVar.f();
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
                w1f.j("Sign-in mode should have been set explicitly by auto-manage.", z);
            } else if (num == null) {
                this.M = Integer.valueOf(f(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            w1f.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue != 3 && intValue != 1) {
                if (intValue != 2) {
                    i2 = intValue;
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i2);
                    w1f.a(sb.toString(), z2);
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
            w1f.a(sb2.toString(), z2);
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
            icd icdVar = this.d;
            if (icdVar != null) {
                icdVar.d();
            }
            Set<eb6> set = (Set) this.K.b;
            for (eb6 eb6Var : set) {
                eb6Var.b = null;
            }
            set.clear();
            LinkedList<ug0> linkedList = this.n;
            for (ug0 ug0Var : linkedList) {
                ug0Var.g.set(null);
                ug0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                mdd mddVar = this.c;
                mddVar.e = false;
                mddVar.f.incrementAndGet();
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
        tbd tbdVar = this.x;
        tbdVar.removeMessages(2);
        tbdVar.removeMessages(1);
        slb slbVar = this.E;
        if (slbVar != null) {
            slbVar.b();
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
        os osVar = this.F;
        Iterator it = ((is) osVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            t25 t25Var = (t25) it.next();
            z |= t25Var.w();
            z2 |= t25Var instanceof ied;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 != 1) {
            if (intValue2 == 2 && z) {
                ?? uqaVar = new uqa(0);
                ?? uqaVar2 = new uqa(0);
                Iterator it2 = ((ks) osVar.entrySet()).iterator();
                t25 t25Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    t25 t25Var3 = (t25) entry.getValue();
                    t25 t25Var4 = t25Var3;
                    t25Var4.getClass();
                    if (true == (t25Var4 instanceof ied)) {
                        t25Var2 = t25Var3;
                    }
                    if (t25Var3.w()) {
                        uqaVar.put((wn) entry.getKey(), t25Var3);
                    } else {
                        uqaVar2.put((wn) entry.getKey(), t25Var3);
                    }
                }
                w1f.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !uqaVar.isEmpty());
                ?? uqaVar3 = new uqa(0);
                ?? uqaVar4 = new uqa(0);
                os osVar2 = this.I;
                Iterator it3 = ((ms) osVar2.keySet()).iterator();
                while (it3.hasNext()) {
                    yn ynVar = (yn) it3.next();
                    wn wnVar = ynVar.b;
                    if (uqaVar.containsKey(wnVar)) {
                        uqaVar3.put(ynVar, (Boolean) osVar2.get(ynVar));
                    } else if (uqaVar2.containsKey(wnVar)) {
                        uqaVar4.put(ynVar, (Boolean) osVar2.get(ynVar));
                    } else {
                        qmb.g("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                        return;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    qdd qddVar = (qdd) arrayList.get(i2);
                    yn ynVar2 = qddVar.a;
                    if (uqaVar3.containsKey(ynVar2)) {
                        arrayList2.add(qddVar);
                    } else if (uqaVar4.containsKey(ynVar2)) {
                        arrayList3.add(qddVar);
                    } else {
                        qmb.g("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                        return;
                    }
                }
                this.d = new tdd(this.f, this, reentrantLock2, this.h, this.y, uqaVar, uqaVar2, this.H, this.J, t25Var2, arrayList2, arrayList3, uqaVar3, uqaVar4);
                return;
            }
            reentrantLock = reentrantLock2;
        } else {
            reentrantLock = reentrantLock2;
            if (z) {
                if (!z2) {
                    osVar = osVar;
                } else {
                    qmb.g("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
            } else {
                qmb.g("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            }
        }
        this.d = new acd(this.f, this, reentrantLock, this.h, this.y, osVar, this.H, this.I, this.J, arrayList, this);
    }

    public final void i() {
        this.c.e = true;
        icd icdVar = this.d;
        w1f.h(icdVar);
        icdVar.a();
    }

    @Override
    public final void j1(android.os.Bundle r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vbd.j1(android.os.Bundle):void");
    }

    @Override
    public final void v(zt2 zt2Var) {
        boolean z;
        y25 y25Var = this.y;
        Context context = this.f;
        int i = zt2Var.b;
        y25Var.getClass();
        int i2 = s35.e;
        if (i == 18) {
            z = true;
        } else if (i == 1) {
            z = s35.d(context);
        } else {
            z = false;
        }
        if (!z) {
            e();
        }
        if (!this.r) {
            mdd mddVar = this.c;
            ud9 ud9Var = mddVar.n;
            if (Looper.myLooper() == ud9Var.getLooper()) {
                ud9Var.removeMessages(1);
                synchronized (mddVar.r) {
                    ArrayList arrayList = mddVar.d;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    AtomicInteger atomicInteger = mddVar.f;
                    int i3 = atomicInteger.get();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        b35 b35Var = (b35) obj;
                        if (!mddVar.e || atomicInteger.get() != i3) {
                            break;
                        } else if (arrayList.contains(b35Var)) {
                            b35Var.onConnectionFailed(zt2Var);
                        }
                    }
                }
                mddVar.e = false;
                mddVar.f.incrementAndGet();
                return;
            }
            qmb.g("onConnectionFailure must only be called on the Handler thread");
        }
    }
}
