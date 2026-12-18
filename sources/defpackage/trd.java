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
public final class trd extends ya5 implements fsd {
    public yyb H;
    public final rt I;
    public Set J;
    public final wk4 K;
    public final rt L;
    public final g36 M;
    public final kn4 N;
    public final ArrayList O;
    public Integer P;
    public final o97 Q;
    public final ReentrantLock b;
    public final ktd c;
    public gsd d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final rrd x;
    public final ua5 y;

    public trd(Context context, ReentrantLock reentrantLock, Looper looper, wk4 wk4Var, rt rtVar, ArrayList arrayList, ArrayList arrayList2, rt rtVar2, int i, ArrayList arrayList3) {
        ua5 ua5Var = ua5.e;
        g36 g36Var = usd.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.J = new HashSet();
        this.N = new kn4((byte) 14);
        this.P = null;
        d99 d99Var = new d99(this, (byte) 22);
        this.f = context;
        this.b = reentrantLock;
        this.c = new ktd(looper, d99Var);
        this.h = looper;
        int i2 = 0;
        this.x = new rrd(this, looper, (byte) 0);
        this.y = ua5Var;
        this.e = -1;
        this.L = rtVar;
        this.I = rtVar2;
        this.O = arrayList3;
        this.Q = new o97((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            wa5 wa5Var = (wa5) obj;
            ktd ktdVar = this.c;
            ktdVar.getClass();
            mif.h(wa5Var);
            synchronized (ktdVar.r) {
                ArrayList arrayList4 = ktdVar.b;
                if (arrayList4.contains(wa5Var)) {
                    String valueOf = String.valueOf(wa5Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(wa5Var);
                }
            }
            if (ktdVar.a.z()) {
                yo9 yo9Var = ktdVar.n;
                yo9Var.sendMessage(yo9Var.obtainMessage(1, wa5Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((xa5) obj2);
        }
        this.K = wk4Var;
        this.M = g36Var;
    }

    public static int h(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            oa5 oa5Var = (oa5) it.next();
            z2 |= oa5Var.w();
            z3 |= oa5Var instanceof jud;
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
    public final boolean a(fud fudVar) {
        gsd gsdVar = this.d;
        if (gsdVar != null && gsdVar.c(fudVar)) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        gsd gsdVar = this.d;
        if (gsdVar != null) {
            gsdVar.f();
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
                mif.j("Sign-in mode should have been set explicitly by auto-manage.", z);
            } else if (num == null) {
                this.P = Integer.valueOf(h(this.I.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.P;
            mif.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue != 3 && intValue != 1) {
                if (intValue != 2) {
                    i2 = intValue;
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i2);
                    mif.a(sb.toString(), z2);
                    j(i2);
                    k();
                    reentrantLock.unlock();
                }
            } else {
                i2 = intValue;
            }
            z2 = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            mif.a(sb2.toString(), z2);
            j(i2);
            k();
            reentrantLock.unlock();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            this.Q.Z();
            gsd gsdVar = this.d;
            if (gsdVar != null) {
                gsdVar.d();
            }
            Set<xj6> set = (Set) this.N.a;
            for (xj6 xj6Var : set) {
                xj6Var.b = null;
            }
            set.clear();
            LinkedList<fi0> linkedList = this.n;
            for (fi0 fi0Var : linkedList) {
                fi0Var.g.set(null);
                fi0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                f();
                ktd ktdVar = this.c;
                ktdVar.e = false;
                ktdVar.f.incrementAndGet();
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    @Override
    public final void e(sw2 sw2Var) {
        boolean z;
        ua5 ua5Var = this.y;
        Context context = this.f;
        int i = sw2Var.b;
        ua5Var.getClass();
        int i2 = ob5.e;
        if (i == 18) {
            z = true;
        } else if (i == 1) {
            z = ob5.d(context);
        } else {
            z = false;
        }
        if (!z) {
            f();
        }
        if (!this.r) {
            ktd ktdVar = this.c;
            yo9 yo9Var = ktdVar.n;
            if (Looper.myLooper() == yo9Var.getLooper()) {
                yo9Var.removeMessages(1);
                synchronized (ktdVar.r) {
                    ArrayList arrayList = ktdVar.d;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    AtomicInteger atomicInteger = ktdVar.f;
                    int i3 = atomicInteger.get();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        xa5 xa5Var = (xa5) obj;
                        if (!ktdVar.e || atomicInteger.get() != i3) {
                            break;
                        } else if (arrayList.contains(xa5Var)) {
                            xa5Var.onConnectionFailed(sw2Var);
                        }
                    }
                }
                ktdVar.e = false;
                ktdVar.f.incrementAndGet();
                return;
            }
            wzb.b("onConnectionFailure must only be called on the Handler thread");
        }
    }

    public final boolean f() {
        if (!this.r) {
            return false;
        }
        this.r = false;
        rrd rrdVar = this.x;
        rrdVar.removeMessages(2);
        rrdVar.removeMessages(1);
        yyb yybVar = this.H;
        if (yybVar != null) {
            yybVar.b();
            this.H = null;
        }
        return true;
    }

    @Override
    public final void g(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.H == null) {
                    try {
                        ua5 ua5Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        srd srdVar = new srd(this);
                        ua5Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        yyb yybVar = new yyb(srdVar);
                        ud.w(applicationContext, yybVar, intentFilter, 2);
                        yybVar.b = applicationContext;
                        if (!ob5.d(applicationContext)) {
                            srdVar.a();
                            yybVar.b();
                            yybVar = null;
                        }
                        this.H = yybVar;
                    } catch (SecurityException unused) {
                    }
                }
                rrd rrdVar = this.x;
                rrdVar.sendMessageDelayed(rrdVar.obtainMessage(1), this.s);
                rrdVar.sendMessageDelayed(rrdVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.Q.a).toArray(new BasePendingResult[0])) {
            basePendingResult.e(o97.e);
        }
        ktd ktdVar = this.c;
        yo9 yo9Var = ktdVar.n;
        if (Looper.myLooper() == yo9Var.getLooper()) {
            yo9Var.removeMessages(1);
            synchronized (ktdVar.r) {
                ktdVar.h = true;
                ArrayList arrayList = ktdVar.b;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = ktdVar.f;
                int i2 = atomicInteger.get();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    wa5 wa5Var = (wa5) obj;
                    if (!ktdVar.e || atomicInteger.get() != i2) {
                        break;
                    } else if (arrayList.contains(wa5Var)) {
                        wa5Var.onConnectionSuspended(i);
                    }
                }
                ktdVar.c.clear();
                ktdVar.h = false;
            }
            ktdVar.e = false;
            ktdVar.f.incrementAndGet();
            if (i == 2) {
                k();
                return;
            }
            return;
        }
        wzb.b("onUnintentionalDisconnection must only be called on the Handler thread");
    }

    public final void i() {
        this.b.lock();
        try {
            if (this.r) {
                k();
            }
        } finally {
            this.b.unlock();
        }
    }

    public final void j(int i) {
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
        rt rtVar = this.I;
        Iterator it = ((kt) rtVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            oa5 oa5Var = (oa5) it.next();
            z |= oa5Var.w();
            z2 |= oa5Var instanceof jud;
        }
        int intValue2 = this.P.intValue();
        ArrayList arrayList = this.O;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 != 1) {
            if (intValue2 == 2 && z) {
                ?? j3bVar = new j3b(0);
                ?? j3bVar2 = new j3b(0);
                Iterator it2 = ((nt) rtVar.entrySet()).iterator();
                oa5 oa5Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    oa5 oa5Var3 = (oa5) entry.getValue();
                    oa5 oa5Var4 = oa5Var3;
                    oa5Var4.getClass();
                    if (true == (oa5Var4 instanceof jud)) {
                        oa5Var2 = oa5Var3;
                    }
                    if (oa5Var3.w()) {
                        j3bVar.put((zo) entry.getKey(), oa5Var3);
                    } else {
                        j3bVar2.put((zo) entry.getKey(), oa5Var3);
                    }
                }
                mif.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !j3bVar.isEmpty());
                ?? j3bVar3 = new j3b(0);
                ?? j3bVar4 = new j3b(0);
                rt rtVar2 = this.L;
                Iterator it3 = ((pt) rtVar2.keySet()).iterator();
                while (it3.hasNext()) {
                    bp bpVar = (bp) it3.next();
                    zo zoVar = bpVar.b;
                    if (j3bVar.containsKey(zoVar)) {
                        j3bVar3.put(bpVar, (Boolean) rtVar2.get(bpVar));
                    } else if (j3bVar2.containsKey(zoVar)) {
                        j3bVar4.put(bpVar, (Boolean) rtVar2.get(bpVar));
                    } else {
                        wzb.b("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                        return;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ptd ptdVar = (ptd) arrayList.get(i2);
                    bp bpVar2 = ptdVar.a;
                    if (j3bVar3.containsKey(bpVar2)) {
                        arrayList2.add(ptdVar);
                    } else if (j3bVar4.containsKey(bpVar2)) {
                        arrayList3.add(ptdVar);
                    } else {
                        wzb.b("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                        return;
                    }
                }
                this.d = new ttd(this.f, this, reentrantLock2, this.h, this.y, j3bVar, j3bVar2, this.K, this.M, oa5Var2, arrayList2, arrayList3, j3bVar3, j3bVar4);
                return;
            }
            reentrantLock = reentrantLock2;
        } else {
            reentrantLock = reentrantLock2;
            if (z) {
                if (!z2) {
                    rtVar = rtVar;
                } else {
                    wzb.b("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
            } else {
                wzb.b("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            }
        }
        this.d = new yrd(this.f, this, reentrantLock, this.h, this.y, rtVar, this.K, this.L, this.M, arrayList, this);
    }

    public final void k() {
        this.c.e = true;
        gsd gsdVar = this.d;
        mif.h(gsdVar);
        gsdVar.a();
    }

    @Override
    public final void y(android.os.Bundle r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.trd.y(android.os.Bundle):void");
    }
}
