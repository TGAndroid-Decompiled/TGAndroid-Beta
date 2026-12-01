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
public final class sbd extends b35 implements ecd {
    public plb E;
    public final os F;
    public Set G;
    public final df4 H;
    public final os I;
    public final ru5 J;
    public final eo3 K;
    public final ArrayList L;
    public Integer M;
    public final t07 N;
    public final ReentrantLock b;
    public final jdd c;
    public fcd d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final qbd x;
    public final x25 y;

    public sbd(Context context, ReentrantLock reentrantLock, Looper looper, df4 df4Var, os osVar, ArrayList arrayList, ArrayList arrayList2, os osVar2, int i, ArrayList arrayList3) {
        x25 x25Var = x25.e;
        ru5 ru5Var = tcd.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new eo3((byte) 15);
        this.M = null;
        tm8 tm8Var = new tm8(this, (byte) 27);
        this.f = context;
        this.b = reentrantLock;
        this.c = new jdd(looper, tm8Var);
        this.h = looper;
        int i2 = 0;
        this.x = new qbd(this, looper, (byte) 0);
        this.y = x25Var;
        this.e = -1;
        this.I = osVar;
        this.F = osVar2;
        this.L = arrayList3;
        this.N = new t07((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            z25 z25Var = (z25) obj;
            jdd jddVar = this.c;
            jddVar.getClass();
            t1f.h(z25Var);
            synchronized (jddVar.r) {
                ArrayList arrayList4 = jddVar.b;
                if (arrayList4.contains(z25Var)) {
                    String valueOf = String.valueOf(z25Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(z25Var);
                }
            }
            if (jddVar.a.t()) {
                rd9 rd9Var = jddVar.n;
                rd9Var.sendMessage(rd9Var.obtainMessage(1, z25Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((a35) obj2);
        }
        this.H = df4Var;
        this.J = ru5Var;
    }

    public static int f(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            s25 s25Var = (s25) it.next();
            z2 |= s25Var.w();
            z3 |= s25Var instanceof fed;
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
                        x25 x25Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        rbd rbdVar = new rbd(this);
                        x25Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        plb plbVar = new plb(rbdVar);
                        qr.n(applicationContext, plbVar, intentFilter);
                        plbVar.b = applicationContext;
                        if (!r35.d(applicationContext)) {
                            rbdVar.a();
                            plbVar.b();
                            plbVar = null;
                        }
                        this.E = plbVar;
                    } catch (SecurityException unused) {
                    }
                }
                qbd qbdVar = this.x;
                qbdVar.sendMessageDelayed(qbdVar.obtainMessage(1), this.s);
                qbdVar.sendMessageDelayed(qbdVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(t07.f);
        }
        jdd jddVar = this.c;
        rd9 rd9Var = jddVar.n;
        if (Looper.myLooper() == rd9Var.getLooper()) {
            rd9Var.removeMessages(1);
            synchronized (jddVar.r) {
                jddVar.h = true;
                ArrayList arrayList = jddVar.b;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = jddVar.f;
                int i2 = atomicInteger.get();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    z25 z25Var = (z25) obj;
                    if (!jddVar.e || atomicInteger.get() != i2) {
                        break;
                    } else if (arrayList.contains(z25Var)) {
                        z25Var.onConnectionSuspended(i);
                    }
                }
                jddVar.c.clear();
                jddVar.h = false;
            }
            jddVar.e = false;
            jddVar.f.incrementAndGet();
            if (i == 2) {
                i();
                return;
            }
            return;
        }
        nmb.g("onUnintentionalDisconnection must only be called on the Handler thread");
    }

    @Override
    public final boolean a(bed bedVar) {
        fcd fcdVar = this.d;
        if (fcdVar != null && fcdVar.b(bedVar)) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        fcd fcdVar = this.d;
        if (fcdVar != null) {
            fcdVar.f();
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
                t1f.j("Sign-in mode should have been set explicitly by auto-manage.", z);
            } else if (num == null) {
                this.M = Integer.valueOf(f(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            t1f.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue != 3 && intValue != 1) {
                if (intValue != 2) {
                    i2 = intValue;
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i2);
                    t1f.a(sb.toString(), z2);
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
            t1f.a(sb2.toString(), z2);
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
            fcd fcdVar = this.d;
            if (fcdVar != null) {
                fcdVar.d();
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
                jdd jddVar = this.c;
                jddVar.e = false;
                jddVar.f.incrementAndGet();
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
        qbd qbdVar = this.x;
        qbdVar.removeMessages(2);
        qbdVar.removeMessages(1);
        plb plbVar = this.E;
        if (plbVar != null) {
            plbVar.b();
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
            s25 s25Var = (s25) it.next();
            z |= s25Var.w();
            z2 |= s25Var instanceof fed;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 != 1) {
            if (intValue2 == 2 && z) {
                ?? rqaVar = new rqa(0);
                ?? rqaVar2 = new rqa(0);
                Iterator it2 = ((ks) osVar.entrySet()).iterator();
                s25 s25Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    s25 s25Var3 = (s25) entry.getValue();
                    s25 s25Var4 = s25Var3;
                    s25Var4.getClass();
                    if (true == (s25Var4 instanceof fed)) {
                        s25Var2 = s25Var3;
                    }
                    if (s25Var3.w()) {
                        rqaVar.put((wn) entry.getKey(), s25Var3);
                    } else {
                        rqaVar2.put((wn) entry.getKey(), s25Var3);
                    }
                }
                t1f.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !rqaVar.isEmpty());
                ?? rqaVar3 = new rqa(0);
                ?? rqaVar4 = new rqa(0);
                os osVar2 = this.I;
                Iterator it3 = ((ms) osVar2.keySet()).iterator();
                while (it3.hasNext()) {
                    yn ynVar = (yn) it3.next();
                    wn wnVar = ynVar.b;
                    if (rqaVar.containsKey(wnVar)) {
                        rqaVar3.put(ynVar, (Boolean) osVar2.get(ynVar));
                    } else if (rqaVar2.containsKey(wnVar)) {
                        rqaVar4.put(ynVar, (Boolean) osVar2.get(ynVar));
                    } else {
                        nmb.g("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                        return;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ndd nddVar = (ndd) arrayList.get(i2);
                    yn ynVar2 = nddVar.a;
                    if (rqaVar3.containsKey(ynVar2)) {
                        arrayList2.add(nddVar);
                    } else if (rqaVar4.containsKey(ynVar2)) {
                        arrayList3.add(nddVar);
                    } else {
                        nmb.g("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                        return;
                    }
                }
                this.d = new qdd(this.f, this, reentrantLock2, this.h, this.y, rqaVar, rqaVar2, this.H, this.J, s25Var2, arrayList2, arrayList3, rqaVar3, rqaVar4);
                return;
            }
            reentrantLock = reentrantLock2;
        } else {
            reentrantLock = reentrantLock2;
            if (z) {
                if (!z2) {
                    osVar = osVar;
                } else {
                    nmb.g("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
            } else {
                nmb.g("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            }
        }
        this.d = new xbd(this.f, this, reentrantLock, this.h, this.y, osVar, this.H, this.I, this.J, arrayList, this);
    }

    public final void i() {
        this.c.e = true;
        fcd fcdVar = this.d;
        t1f.h(fcdVar);
        fcdVar.a();
    }

    @Override
    public final void j1(android.os.Bundle r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sbd.j1(android.os.Bundle):void");
    }

    @Override
    public final void v(zt2 zt2Var) {
        boolean z;
        x25 x25Var = this.y;
        Context context = this.f;
        int i = zt2Var.b;
        x25Var.getClass();
        int i2 = r35.e;
        if (i == 18) {
            z = true;
        } else if (i == 1) {
            z = r35.d(context);
        } else {
            z = false;
        }
        if (!z) {
            e();
        }
        if (!this.r) {
            jdd jddVar = this.c;
            rd9 rd9Var = jddVar.n;
            if (Looper.myLooper() == rd9Var.getLooper()) {
                rd9Var.removeMessages(1);
                synchronized (jddVar.r) {
                    ArrayList arrayList = jddVar.d;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    AtomicInteger atomicInteger = jddVar.f;
                    int i3 = atomicInteger.get();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        a35 a35Var = (a35) obj;
                        if (!jddVar.e || atomicInteger.get() != i3) {
                            break;
                        } else if (arrayList.contains(a35Var)) {
                            a35Var.onConnectionFailed(zt2Var);
                        }
                    }
                }
                jddVar.e = false;
                jddVar.f.incrementAndGet();
                return;
            }
            nmb.g("onConnectionFailure must only be called on the Handler thread");
        }
    }
}
