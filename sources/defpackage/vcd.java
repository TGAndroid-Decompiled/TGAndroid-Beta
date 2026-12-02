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
public final class vcd extends w35 implements hdd {
    public mmb E;
    public final bt F;
    public Set G;
    public final zf4 H;
    public final bt I;
    public final mv5 J;
    public final zo3 K;
    public final ArrayList L;
    public Integer M;
    public final n17 N;
    public final ReentrantLock b;
    public final med c;
    public idd d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final tcd x;
    public final s35 y;

    public vcd(Context context, ReentrantLock reentrantLock, Looper looper, zf4 zf4Var, bt btVar, ArrayList arrayList, ArrayList arrayList2, bt btVar2, int i, ArrayList arrayList3) {
        s35 s35Var = s35.e;
        mv5 mv5Var = wdd.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new zo3((byte) 13);
        this.M = null;
        yc9 yc9Var = new yc9(this, (byte) 20);
        this.f = context;
        this.b = reentrantLock;
        this.c = new med(looper, yc9Var);
        this.h = looper;
        int i2 = 0;
        this.x = new tcd(this, looper, (byte) 0);
        this.y = s35Var;
        this.e = -1;
        this.I = btVar;
        this.F = btVar2;
        this.L = arrayList3;
        this.N = new n17((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            u35 u35Var = (u35) obj;
            med medVar = this.c;
            medVar.getClass();
            v2f.h(u35Var);
            synchronized (medVar.r) {
                ArrayList arrayList4 = medVar.b;
                if (arrayList4.contains(u35Var)) {
                    String valueOf = String.valueOf(u35Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(u35Var);
                }
            }
            if (medVar.a.p()) {
                le9 le9Var = medVar.n;
                le9Var.sendMessage(le9Var.obtainMessage(1, u35Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((v35) obj2);
        }
        this.H = zf4Var;
        this.J = mv5Var;
    }

    public static int g(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            n35 n35Var = (n35) it.next();
            z2 |= n35Var.w();
            z3 |= n35Var instanceof jfd;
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
    public final boolean a(ffd ffdVar) {
        idd iddVar = this.d;
        if (iddVar != null && iddVar.b(ffdVar)) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        idd iddVar = this.d;
        if (iddVar != null) {
            iddVar.f();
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
                v2f.j("Sign-in mode should have been set explicitly by auto-manage.", z);
            } else if (num == null) {
                this.M = Integer.valueOf(g(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            v2f.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue != 3 && intValue != 1) {
                if (intValue != 2) {
                    i2 = intValue;
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i2);
                    v2f.a(sb.toString(), z2);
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
            v2f.a(sb2.toString(), z2);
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
            idd iddVar = this.d;
            if (iddVar != null) {
                iddVar.d();
            }
            Set<yb6> set = (Set) this.K.b;
            for (yb6 yb6Var : set) {
                yb6Var.b = null;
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
                med medVar = this.c;
                medVar.e = false;
                medVar.f.incrementAndGet();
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
        tcd tcdVar = this.x;
        tcdVar.removeMessages(2);
        tcdVar.removeMessages(1);
        mmb mmbVar = this.E;
        if (mmbVar != null) {
            mmbVar.b();
            this.E = null;
        }
        return true;
    }

    @Override
    public final void f(ru2 ru2Var) {
        boolean z;
        s35 s35Var = this.y;
        Context context = this.f;
        int i = ru2Var.b;
        s35Var.getClass();
        int i2 = m45.e;
        if (i == 18) {
            z = true;
        } else if (i == 1) {
            z = m45.d(context);
        } else {
            z = false;
        }
        if (!z) {
            e();
        }
        if (!this.r) {
            med medVar = this.c;
            le9 le9Var = medVar.n;
            if (Looper.myLooper() == le9Var.getLooper()) {
                le9Var.removeMessages(1);
                synchronized (medVar.r) {
                    ArrayList arrayList = medVar.d;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    AtomicInteger atomicInteger = medVar.f;
                    int i3 = atomicInteger.get();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        v35 v35Var = (v35) obj;
                        if (!medVar.e || atomicInteger.get() != i3) {
                            break;
                        } else if (arrayList.contains(v35Var)) {
                            v35Var.onConnectionFailed(ru2Var);
                        }
                    }
                }
                medVar.e = false;
                medVar.f.incrementAndGet();
                return;
            }
            knb.g("onConnectionFailure must only be called on the Handler thread");
        }
    }

    @Override
    public final void g1(android.os.Bundle r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vcd.g1(android.os.Bundle):void");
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
            n35 n35Var = (n35) it.next();
            z |= n35Var.w();
            z2 |= n35Var instanceof jfd;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 != 1) {
            if (intValue2 == 2 && z) {
                ?? lraVar = new lra(0);
                ?? lraVar2 = new lra(0);
                Iterator it2 = ((xs) btVar.entrySet()).iterator();
                n35 n35Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    n35 n35Var3 = (n35) entry.getValue();
                    n35 n35Var4 = n35Var3;
                    n35Var4.getClass();
                    if (true == (n35Var4 instanceof jfd)) {
                        n35Var2 = n35Var3;
                    }
                    if (n35Var3.w()) {
                        lraVar.put((ko) entry.getKey(), n35Var3);
                    } else {
                        lraVar2.put((ko) entry.getKey(), n35Var3);
                    }
                }
                v2f.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !lraVar.isEmpty());
                ?? lraVar3 = new lra(0);
                ?? lraVar4 = new lra(0);
                bt btVar2 = this.I;
                Iterator it3 = ((zs) btVar2.keySet()).iterator();
                while (it3.hasNext()) {
                    mo moVar = (mo) it3.next();
                    ko koVar = moVar.b;
                    if (lraVar.containsKey(koVar)) {
                        lraVar3.put(moVar, (Boolean) btVar2.get(moVar));
                    } else if (lraVar2.containsKey(koVar)) {
                        lraVar4.put(moVar, (Boolean) btVar2.get(moVar));
                    } else {
                        knb.g("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                        return;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    qed qedVar = (qed) arrayList.get(i2);
                    mo moVar2 = qedVar.a;
                    if (lraVar3.containsKey(moVar2)) {
                        arrayList2.add(qedVar);
                    } else if (lraVar4.containsKey(moVar2)) {
                        arrayList3.add(qedVar);
                    } else {
                        knb.g("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                        return;
                    }
                }
                this.d = new ted(this.f, this, reentrantLock2, this.h, this.y, lraVar, lraVar2, this.H, this.J, n35Var2, arrayList2, arrayList3, lraVar3, lraVar4);
                return;
            }
            reentrantLock = reentrantLock2;
        } else {
            reentrantLock = reentrantLock2;
            if (z) {
                if (!z2) {
                    btVar = btVar;
                } else {
                    knb.g("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
            } else {
                knb.g("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            }
        }
        this.d = new add(this.f, this, reentrantLock, this.h, this.y, btVar, this.H, this.I, this.J, arrayList, this);
    }

    public final void j() {
        this.c.e = true;
        idd iddVar = this.d;
        v2f.h(iddVar);
        iddVar.a();
    }

    @Override
    public final void z0(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.E == null) {
                    try {
                        s35 s35Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        ucd ucdVar = new ucd(this);
                        s35Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        mmb mmbVar = new mmb(ucdVar);
                        ds.n(applicationContext, mmbVar, intentFilter);
                        mmbVar.b = applicationContext;
                        if (!m45.d(applicationContext)) {
                            ucdVar.a();
                            mmbVar.b();
                            mmbVar = null;
                        }
                        this.E = mmbVar;
                    } catch (SecurityException unused) {
                    }
                }
                tcd tcdVar = this.x;
                tcdVar.sendMessageDelayed(tcdVar.obtainMessage(1), this.s);
                tcdVar.sendMessageDelayed(tcdVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(n17.f);
        }
        med medVar = this.c;
        le9 le9Var = medVar.n;
        if (Looper.myLooper() == le9Var.getLooper()) {
            le9Var.removeMessages(1);
            synchronized (medVar.r) {
                medVar.h = true;
                ArrayList arrayList = medVar.b;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = medVar.f;
                int i2 = atomicInteger.get();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    u35 u35Var = (u35) obj;
                    if (!medVar.e || atomicInteger.get() != i2) {
                        break;
                    } else if (arrayList.contains(u35Var)) {
                        u35Var.onConnectionSuspended(i);
                    }
                }
                medVar.c.clear();
                medVar.h = false;
            }
            medVar.e = false;
            medVar.f.incrementAndGet();
            if (i == 2) {
                j();
                return;
            }
            return;
        }
        knb.g("onUnintentionalDisconnection must only be called on the Handler thread");
    }
}
