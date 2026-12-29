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
public final class q7g extends z75 implements c8g {
    public drb H;
    public final bu I;
    public Set J;
    public final bi4 K;
    public final bu L;
    public final sy5 M;
    public final zd3 N;
    public final ArrayList O;
    public Integer P;
    public final c57 Q;
    public final ReentrantLock b;
    public final h9g c;
    public d8g d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final o7g x;
    public final v75 y;

    public q7g(Context context, ReentrantLock reentrantLock, Looper looper, bi4 bi4Var, bu buVar, ArrayList arrayList, ArrayList arrayList2, bu buVar2, int i, ArrayList arrayList3) {
        v75 v75Var = v75.e;
        sy5 sy5Var = r8g.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.J = new HashSet();
        this.N = new zd3();
        this.P = null;
        whe wheVar = new whe(this, (byte) 8);
        this.f = context;
        this.b = reentrantLock;
        this.c = new h9g(looper, wheVar);
        this.h = looper;
        int i2 = 0;
        this.x = new o7g(this, looper, (byte) 0);
        this.y = v75Var;
        this.e = -1;
        this.L = buVar;
        this.I = buVar2;
        this.O = arrayList3;
        this.Q = new c57((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            x75 x75Var = (x75) obj;
            h9g h9gVar = this.c;
            h9gVar.getClass();
            ryh.h(x75Var);
            synchronized (h9gVar.r) {
                ArrayList arrayList4 = h9gVar.b;
                if (arrayList4.contains(x75Var)) {
                    String valueOf = String.valueOf(x75Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(x75Var);
                }
            }
            if (h9gVar.a.c()) {
                yi9 yi9Var = h9gVar.n;
                yi9Var.sendMessage(yi9Var.obtainMessage(1, x75Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((y75) obj2);
        }
        this.K = bi4Var;
        this.M = sy5Var;
    }

    public static int f(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            q75 q75Var = (q75) it.next();
            z2 |= q75Var.w();
            z3 |= q75Var instanceof fag;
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
    public final void I(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.H == null) {
                    try {
                        v75 v75Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        p7g p7gVar = new p7g(this);
                        v75Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        drb drbVar = new drb(p7gVar);
                        pe.w(applicationContext, drbVar, intentFilter, 2);
                        drbVar.b = applicationContext;
                        if (!p85.d(applicationContext)) {
                            p7gVar.a();
                            drbVar.b();
                            drbVar = null;
                        }
                        this.H = drbVar;
                    } catch (SecurityException unused) {
                    }
                }
                o7g o7gVar = this.x;
                o7gVar.sendMessageDelayed(o7gVar.obtainMessage(1), this.s);
                o7gVar.sendMessageDelayed(o7gVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.Q.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(c57.f);
        }
        h9g h9gVar = this.c;
        yi9 yi9Var = h9gVar.n;
        if (Looper.myLooper() == yi9Var.getLooper()) {
            yi9Var.removeMessages(1);
            synchronized (h9gVar.r) {
                h9gVar.h = true;
                ArrayList arrayList = h9gVar.b;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = h9gVar.f;
                int i2 = atomicInteger.get();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    x75 x75Var = (x75) obj;
                    if (!h9gVar.e || atomicInteger.get() != i2) {
                        break;
                    } else if (arrayList.contains(x75Var)) {
                        x75Var.onConnectionSuspended(i);
                    }
                }
                h9gVar.c.clear();
                h9gVar.h = false;
            }
            h9gVar.e = false;
            h9gVar.f.incrementAndGet();
            if (i == 2) {
                j();
                return;
            }
            return;
        }
        rfe.b("onUnintentionalDisconnection must only be called on the Handler thread");
    }

    @Override
    public final void V(android.os.Bundle r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q7g.V(android.os.Bundle):void");
    }

    @Override
    public final boolean a(bag bagVar) {
        d8g d8gVar = this.d;
        if (d8gVar != null && d8gVar.a(bagVar)) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        d8g d8gVar = this.d;
        if (d8gVar != null) {
            d8gVar.f();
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
                ryh.j("Sign-in mode should have been set explicitly by auto-manage.", z);
            } else if (num == null) {
                this.P = Integer.valueOf(f(this.I.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.P;
            ryh.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue != 3 && intValue != 1) {
                if (intValue != 2) {
                    i2 = intValue;
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i2);
                    ryh.a(sb.toString(), z2);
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
            ryh.a(sb2.toString(), z2);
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
            d8g d8gVar = this.d;
            if (d8gVar != null) {
                d8gVar.b();
            }
            Set<ze6> set = (Set) this.N.b;
            for (ze6 ze6Var : set) {
                ze6Var.b = null;
            }
            set.clear();
            LinkedList<ji0> linkedList = this.n;
            for (ji0 ji0Var : linkedList) {
                ji0Var.g.set(null);
                ji0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                h9g h9gVar = this.c;
                h9gVar.e = false;
                h9gVar.f.incrementAndGet();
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
        o7g o7gVar = this.x;
        o7gVar.removeMessages(2);
        o7gVar.removeMessages(1);
        drb drbVar = this.H;
        if (drbVar != null) {
            drbVar.b();
            this.H = null;
        }
        return true;
    }

    public final void g() {
        this.b.lock();
        try {
            if (this.r) {
                j();
            }
        } finally {
            this.b.unlock();
        }
    }

    @Override
    public final void h(wu2 wu2Var) {
        boolean z;
        v75 v75Var = this.y;
        Context context = this.f;
        int i = wu2Var.b;
        v75Var.getClass();
        int i2 = p85.e;
        if (i == 18) {
            z = true;
        } else if (i == 1) {
            z = p85.d(context);
        } else {
            z = false;
        }
        if (!z) {
            e();
        }
        if (!this.r) {
            h9g h9gVar = this.c;
            yi9 yi9Var = h9gVar.n;
            if (Looper.myLooper() == yi9Var.getLooper()) {
                yi9Var.removeMessages(1);
                synchronized (h9gVar.r) {
                    ArrayList arrayList = h9gVar.d;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    AtomicInteger atomicInteger = h9gVar.f;
                    int i3 = atomicInteger.get();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        y75 y75Var = (y75) obj;
                        if (!h9gVar.e || atomicInteger.get() != i3) {
                            break;
                        } else if (arrayList.contains(y75Var)) {
                            y75Var.onConnectionFailed(wu2Var);
                        }
                    }
                }
                h9gVar.e = false;
                h9gVar.f.incrementAndGet();
                return;
            }
            rfe.b("onConnectionFailure must only be called on the Handler thread");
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
        bu buVar = this.I;
        Iterator it = ((ut) buVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            q75 q75Var = (q75) it.next();
            z |= q75Var.w();
            z2 |= q75Var instanceof fag;
        }
        int intValue2 = this.P.intValue();
        ArrayList arrayList = this.O;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 != 1) {
            if (intValue2 == 2 && z) {
                ?? qvaVar = new qva(0);
                ?? qvaVar2 = new qva(0);
                Iterator it2 = ((xt) buVar.entrySet()).iterator();
                q75 q75Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    q75 q75Var3 = (q75) entry.getValue();
                    q75 q75Var4 = q75Var3;
                    q75Var4.getClass();
                    if (true == (q75Var4 instanceof fag)) {
                        q75Var2 = q75Var3;
                    }
                    if (q75Var3.w()) {
                        qvaVar.put((kp) entry.getKey(), q75Var3);
                    } else {
                        qvaVar2.put((kp) entry.getKey(), q75Var3);
                    }
                }
                ryh.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !qvaVar.isEmpty());
                ?? qvaVar3 = new qva(0);
                ?? qvaVar4 = new qva(0);
                bu buVar2 = this.L;
                Iterator it3 = ((zt) buVar2.keySet()).iterator();
                while (it3.hasNext()) {
                    mp mpVar = (mp) it3.next();
                    kp kpVar = mpVar.b;
                    if (qvaVar.containsKey(kpVar)) {
                        qvaVar3.put(mpVar, (Boolean) buVar2.get(mpVar));
                    } else if (qvaVar2.containsKey(kpVar)) {
                        qvaVar4.put(mpVar, (Boolean) buVar2.get(mpVar));
                    } else {
                        rfe.b("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                        return;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    m9g m9gVar = (m9g) arrayList.get(i2);
                    mp mpVar2 = m9gVar.a;
                    if (qvaVar3.containsKey(mpVar2)) {
                        arrayList2.add(m9gVar);
                    } else if (qvaVar4.containsKey(mpVar2)) {
                        arrayList3.add(m9gVar);
                    } else {
                        rfe.b("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                        return;
                    }
                }
                this.d = new q9g(this.f, this, reentrantLock2, this.h, this.y, qvaVar, qvaVar2, this.K, this.M, q75Var2, arrayList2, arrayList3, qvaVar3, qvaVar4);
                return;
            }
            reentrantLock = reentrantLock2;
        } else {
            reentrantLock = reentrantLock2;
            if (z) {
                if (!z2) {
                    buVar = buVar;
                } else {
                    rfe.b("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
            } else {
                rfe.b("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            }
        }
        this.d = new v7g(this.f, this, reentrantLock, this.h, this.y, buVar, this.K, this.L, this.M, arrayList, this);
    }

    public final void j() {
        this.c.e = true;
        d8g d8gVar = this.d;
        ryh.h(d8gVar);
        d8gVar.d();
    }
}
