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
public final class ucd extends v35 implements gdd {
    public lmb E;
    public final bt F;
    public Set G;
    public final yf4 H;
    public final bt I;
    public final lv5 J;
    public final zo3 K;
    public final ArrayList L;
    public Integer M;
    public final m17 N;
    public final ReentrantLock b;
    public final led c;
    public hdd d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final scd x;
    public final r35 y;

    public ucd(Context context, ReentrantLock reentrantLock, Looper looper, yf4 yf4Var, bt btVar, ArrayList arrayList, ArrayList arrayList2, bt btVar2, int i, ArrayList arrayList3) {
        r35 r35Var = r35.e;
        lv5 lv5Var = vdd.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new zo3((byte) 13);
        this.M = null;
        xc9 xc9Var = new xc9(this, (byte) 20);
        this.f = context;
        this.b = reentrantLock;
        this.c = new led(looper, xc9Var);
        this.h = looper;
        int i2 = 0;
        this.x = new scd(this, looper, (byte) 0);
        this.y = r35Var;
        this.e = -1;
        this.I = btVar;
        this.F = btVar2;
        this.L = arrayList3;
        this.N = new m17((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            t35 t35Var = (t35) obj;
            led ledVar = this.c;
            ledVar.getClass();
            u2f.h(t35Var);
            synchronized (ledVar.r) {
                ArrayList arrayList4 = ledVar.b;
                if (arrayList4.contains(t35Var)) {
                    String valueOf = String.valueOf(t35Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(t35Var);
                }
            }
            if (ledVar.a.p()) {
                ke9 ke9Var = ledVar.n;
                ke9Var.sendMessage(ke9Var.obtainMessage(1, t35Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((u35) obj2);
        }
        this.H = yf4Var;
        this.J = lv5Var;
    }

    public static int g(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            m35 m35Var = (m35) it.next();
            z2 |= m35Var.w();
            z3 |= m35Var instanceof ifd;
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
    public final boolean a(efd efdVar) {
        hdd hddVar = this.d;
        if (hddVar != null && hddVar.b(efdVar)) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        hdd hddVar = this.d;
        if (hddVar != null) {
            hddVar.f();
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
                u2f.j("Sign-in mode should have been set explicitly by auto-manage.", z);
            } else if (num == null) {
                this.M = Integer.valueOf(g(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            u2f.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue != 3 && intValue != 1) {
                if (intValue != 2) {
                    i2 = intValue;
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i2);
                    u2f.a(sb.toString(), z2);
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
            u2f.a(sb2.toString(), z2);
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
            this.N.Y();
            hdd hddVar = this.d;
            if (hddVar != null) {
                hddVar.d();
            }
            Set<xb6> set = (Set) this.K.b;
            for (xb6 xb6Var : set) {
                xb6Var.b = null;
            }
            set.clear();
            LinkedList<hh0> linkedList = this.n;
            for (hh0 hh0Var : linkedList) {
                hh0Var.g.set(null);
                hh0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                led ledVar = this.c;
                ledVar.e = false;
                ledVar.f.incrementAndGet();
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
        scd scdVar = this.x;
        scdVar.removeMessages(2);
        scdVar.removeMessages(1);
        lmb lmbVar = this.E;
        if (lmbVar != null) {
            lmbVar.b();
            this.E = null;
        }
        return true;
    }

    @Override
    public final void f(ru2 ru2Var) {
        boolean z;
        r35 r35Var = this.y;
        Context context = this.f;
        int i = ru2Var.b;
        r35Var.getClass();
        int i2 = l45.e;
        if (i == 18) {
            z = true;
        } else if (i == 1) {
            z = l45.d(context);
        } else {
            z = false;
        }
        if (!z) {
            e();
        }
        if (!this.r) {
            led ledVar = this.c;
            ke9 ke9Var = ledVar.n;
            if (Looper.myLooper() == ke9Var.getLooper()) {
                ke9Var.removeMessages(1);
                synchronized (ledVar.r) {
                    ArrayList arrayList = ledVar.d;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    AtomicInteger atomicInteger = ledVar.f;
                    int i3 = atomicInteger.get();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        u35 u35Var = (u35) obj;
                        if (!ledVar.e || atomicInteger.get() != i3) {
                            break;
                        } else if (arrayList.contains(u35Var)) {
                            u35Var.onConnectionFailed(ru2Var);
                        }
                    }
                }
                ledVar.e = false;
                ledVar.f.incrementAndGet();
                return;
            }
            jnb.g("onConnectionFailure must only be called on the Handler thread");
        }
    }

    @Override
    public final void g1(android.os.Bundle r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ucd.g1(android.os.Bundle):void");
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
        bt btVar = this.F;
        Iterator it = ((vs) btVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            m35 m35Var = (m35) it.next();
            z |= m35Var.w();
            z2 |= m35Var instanceof ifd;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 != 1) {
            if (intValue2 == 2 && z) {
                ?? kraVar = new kra(0);
                ?? kraVar2 = new kra(0);
                Iterator it2 = ((xs) btVar.entrySet()).iterator();
                m35 m35Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    m35 m35Var3 = (m35) entry.getValue();
                    m35 m35Var4 = m35Var3;
                    m35Var4.getClass();
                    if (true == (m35Var4 instanceof ifd)) {
                        m35Var2 = m35Var3;
                    }
                    if (m35Var3.w()) {
                        kraVar.put((ko) entry.getKey(), m35Var3);
                    } else {
                        kraVar2.put((ko) entry.getKey(), m35Var3);
                    }
                }
                u2f.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !kraVar.isEmpty());
                ?? kraVar3 = new kra(0);
                ?? kraVar4 = new kra(0);
                bt btVar2 = this.I;
                Iterator it3 = ((zs) btVar2.keySet()).iterator();
                while (it3.hasNext()) {
                    mo moVar = (mo) it3.next();
                    ko koVar = moVar.b;
                    if (kraVar.containsKey(koVar)) {
                        kraVar3.put(moVar, (Boolean) btVar2.get(moVar));
                    } else if (kraVar2.containsKey(koVar)) {
                        kraVar4.put(moVar, (Boolean) btVar2.get(moVar));
                    } else {
                        jnb.g("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                        return;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ped pedVar = (ped) arrayList.get(i2);
                    mo moVar2 = pedVar.a;
                    if (kraVar3.containsKey(moVar2)) {
                        arrayList2.add(pedVar);
                    } else if (kraVar4.containsKey(moVar2)) {
                        arrayList3.add(pedVar);
                    } else {
                        jnb.g("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                        return;
                    }
                }
                this.d = new sed(this.f, this, reentrantLock2, this.h, this.y, kraVar, kraVar2, this.H, this.J, m35Var2, arrayList2, arrayList3, kraVar3, kraVar4);
                return;
            }
            reentrantLock = reentrantLock2;
        } else {
            reentrantLock = reentrantLock2;
            if (z) {
                if (!z2) {
                    btVar = btVar;
                } else {
                    jnb.g("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
            } else {
                jnb.g("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            }
        }
        this.d = new zcd(this.f, this, reentrantLock, this.h, this.y, btVar, this.H, this.I, this.J, arrayList, this);
    }

    public final void j() {
        this.c.e = true;
        hdd hddVar = this.d;
        u2f.h(hddVar);
        hddVar.a();
    }

    @Override
    public final void z0(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.E == null) {
                    try {
                        r35 r35Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        tcd tcdVar = new tcd(this);
                        r35Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        lmb lmbVar = new lmb(tcdVar);
                        ds.n(applicationContext, lmbVar, intentFilter);
                        lmbVar.b = applicationContext;
                        if (!l45.d(applicationContext)) {
                            tcdVar.a();
                            lmbVar.b();
                            lmbVar = null;
                        }
                        this.E = lmbVar;
                    } catch (SecurityException unused) {
                    }
                }
                scd scdVar = this.x;
                scdVar.sendMessageDelayed(scdVar.obtainMessage(1), this.s);
                scdVar.sendMessageDelayed(scdVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(m17.f);
        }
        led ledVar = this.c;
        ke9 ke9Var = ledVar.n;
        if (Looper.myLooper() == ke9Var.getLooper()) {
            ke9Var.removeMessages(1);
            synchronized (ledVar.r) {
                ledVar.h = true;
                ArrayList arrayList = ledVar.b;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = ledVar.f;
                int i2 = atomicInteger.get();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    t35 t35Var = (t35) obj;
                    if (!ledVar.e || atomicInteger.get() != i2) {
                        break;
                    } else if (arrayList.contains(t35Var)) {
                        t35Var.onConnectionSuspended(i);
                    }
                }
                ledVar.c.clear();
                ledVar.h = false;
            }
            ledVar.e = false;
            ledVar.f.incrementAndGet();
            if (i == 2) {
                j();
                return;
            }
            return;
        }
        jnb.g("onUnintentionalDisconnection must only be called on the Handler thread");
    }
}
