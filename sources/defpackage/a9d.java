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
public final class a9d extends j15 implements m9d {
    public gjb E;
    public final ps F;
    public Set G;
    public final f0c H;
    public final ps I;
    public final rs5 J;
    public final jj3 K;
    public final ArrayList L;
    public Integer M;
    public final uy6 N;
    public final ReentrantLock b;
    public final rad c;
    public n9d d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final y8d x;
    public final f15 y;

    public a9d(Context context, ReentrantLock reentrantLock, Looper looper, f0c f0cVar, ps psVar, ArrayList arrayList, ArrayList arrayList2, ps psVar2, int i, ArrayList arrayList3) {
        f15 f15Var = f15.e;
        rs5 rs5Var = bad.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new jj3((byte) 16);
        this.M = null;
        us8 us8Var = new us8(this, (byte) 27);
        this.f = context;
        this.b = reentrantLock;
        this.c = new rad(looper, us8Var);
        this.h = looper;
        int i2 = 0;
        this.x = new y8d(this, looper, (byte) 0);
        this.y = f15Var;
        this.e = -1;
        this.I = psVar;
        this.F = psVar2;
        this.L = arrayList3;
        this.N = new uy6((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            h15 h15Var = (h15) obj;
            rad radVar = this.c;
            radVar.getClass();
            vye.h(h15Var);
            synchronized (radVar.r) {
                ArrayList arrayList4 = radVar.b;
                if (arrayList4.contains(h15Var)) {
                    String valueOf = String.valueOf(h15Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(h15Var);
                }
            }
            if (radVar.a.s()) {
                jb9 jb9Var = radVar.n;
                jb9Var.sendMessage(jb9Var.obtainMessage(1, h15Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((i15) obj2);
        }
        this.H = f0cVar;
        this.J = rs5Var;
    }

    public static int f(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            a15 a15Var = (a15) it.next();
            z2 |= a15Var.w();
            z3 |= a15Var instanceof nbd;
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
    public final boolean a(jbd jbdVar) {
        n9d n9dVar = this.d;
        if (n9dVar != null && n9dVar.b(jbdVar)) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        n9d n9dVar = this.d;
        if (n9dVar != null) {
            n9dVar.f();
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
                vye.j("Sign-in mode should have been set explicitly by auto-manage.", z);
            } else if (num == null) {
                this.M = Integer.valueOf(f(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            vye.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue != 3 && intValue != 1) {
                if (intValue != 2) {
                    i2 = intValue;
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i2);
                    vye.a(sb.toString(), z2);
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
            vye.a(sb2.toString(), z2);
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
            n9d n9dVar = this.d;
            if (n9dVar != null) {
                n9dVar.d();
            }
            Set<d96> set = (Set) this.K.b;
            for (d96 d96Var : set) {
                d96Var.b = null;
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
                rad radVar = this.c;
                radVar.e = false;
                radVar.f.incrementAndGet();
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
        y8d y8dVar = this.x;
        y8dVar.removeMessages(2);
        y8dVar.removeMessages(1);
        gjb gjbVar = this.E;
        if (gjbVar != null) {
            gjbVar.b();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a9d.g1(android.os.Bundle):void");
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
            a15 a15Var = (a15) it.next();
            z |= a15Var.w();
            z2 |= a15Var instanceof nbd;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 != 1) {
            if (intValue2 == 2 && z) {
                ?? goaVar = new goa(0);
                ?? goaVar2 = new goa(0);
                Iterator it2 = ((ls) psVar.entrySet()).iterator();
                a15 a15Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    a15 a15Var3 = (a15) entry.getValue();
                    a15 a15Var4 = a15Var3;
                    a15Var4.getClass();
                    if (true == (a15Var4 instanceof nbd)) {
                        a15Var2 = a15Var3;
                    }
                    if (a15Var3.w()) {
                        goaVar.put((wn) entry.getKey(), a15Var3);
                    } else {
                        goaVar2.put((wn) entry.getKey(), a15Var3);
                    }
                }
                vye.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !goaVar.isEmpty());
                ?? goaVar3 = new goa(0);
                ?? goaVar4 = new goa(0);
                ps psVar2 = this.I;
                Iterator it3 = ((ns) psVar2.keySet()).iterator();
                while (it3.hasNext()) {
                    yn ynVar = (yn) it3.next();
                    wn wnVar = ynVar.b;
                    if (goaVar.containsKey(wnVar)) {
                        goaVar3.put(ynVar, (Boolean) psVar2.get(ynVar));
                    } else if (goaVar2.containsKey(wnVar)) {
                        goaVar4.put(ynVar, (Boolean) psVar2.get(ynVar));
                    } else {
                        wtb.i("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                        return;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    vad vadVar = (vad) arrayList.get(i2);
                    yn ynVar2 = vadVar.a;
                    if (goaVar3.containsKey(ynVar2)) {
                        arrayList2.add(vadVar);
                    } else if (goaVar4.containsKey(ynVar2)) {
                        arrayList3.add(vadVar);
                    } else {
                        wtb.i("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                        return;
                    }
                }
                this.d = new yad(this.f, this, reentrantLock2, this.h, this.y, goaVar, goaVar2, this.H, this.J, a15Var2, arrayList2, arrayList3, goaVar3, goaVar4);
                return;
            }
            reentrantLock = reentrantLock2;
        } else {
            reentrantLock = reentrantLock2;
            if (z) {
                if (!z2) {
                    psVar = psVar;
                } else {
                    wtb.i("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
            } else {
                wtb.i("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            }
        }
        this.d = new f9d(this.f, this, reentrantLock, this.h, this.y, psVar, this.H, this.I, this.J, arrayList, this);
    }

    public final void i() {
        this.c.e = true;
        n9d n9dVar = this.d;
        vye.h(n9dVar);
        n9dVar.a();
    }

    @Override
    public final void w(ft2 ft2Var) {
        boolean z;
        f15 f15Var = this.y;
        Context context = this.f;
        int i = ft2Var.b;
        f15Var.getClass();
        int i2 = z15.e;
        if (i == 18) {
            z = true;
        } else if (i == 1) {
            z = z15.d(context);
        } else {
            z = false;
        }
        if (!z) {
            e();
        }
        if (!this.r) {
            rad radVar = this.c;
            jb9 jb9Var = radVar.n;
            if (Looper.myLooper() == jb9Var.getLooper()) {
                jb9Var.removeMessages(1);
                synchronized (radVar.r) {
                    ArrayList arrayList = radVar.d;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    AtomicInteger atomicInteger = radVar.f;
                    int i3 = atomicInteger.get();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        i15 i15Var = (i15) obj;
                        if (!radVar.e || atomicInteger.get() != i3) {
                            break;
                        } else if (arrayList.contains(i15Var)) {
                            i15Var.onConnectionFailed(ft2Var);
                        }
                    }
                }
                radVar.e = false;
                radVar.f.incrementAndGet();
                return;
            }
            wtb.i("onConnectionFailure must only be called on the Handler thread");
        }
    }

    @Override
    public final void z0(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.E == null) {
                    try {
                        f15 f15Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        z8d z8dVar = new z8d(this);
                        f15Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        gjb gjbVar = new gjb(z8dVar);
                        rr.n(applicationContext, gjbVar, intentFilter);
                        gjbVar.b = applicationContext;
                        if (!z15.d(applicationContext)) {
                            z8dVar.a();
                            gjbVar.b();
                            gjbVar = null;
                        }
                        this.E = gjbVar;
                    } catch (SecurityException unused) {
                    }
                }
                y8d y8dVar = this.x;
                y8dVar.sendMessageDelayed(y8dVar.obtainMessage(1), this.s);
                y8dVar.sendMessageDelayed(y8dVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(uy6.f);
        }
        rad radVar = this.c;
        jb9 jb9Var = radVar.n;
        if (Looper.myLooper() == jb9Var.getLooper()) {
            jb9Var.removeMessages(1);
            synchronized (radVar.r) {
                radVar.h = true;
                ArrayList arrayList = radVar.b;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = radVar.f;
                int i2 = atomicInteger.get();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    h15 h15Var = (h15) obj;
                    if (!radVar.e || atomicInteger.get() != i2) {
                        break;
                    } else if (arrayList.contains(h15Var)) {
                        h15Var.onConnectionSuspended(i);
                    }
                }
                radVar.c.clear();
                radVar.h = false;
            }
            radVar.e = false;
            radVar.f.incrementAndGet();
            if (i == 2) {
                i();
                return;
            }
            return;
        }
        wtb.i("onUnintentionalDisconnection must only be called on the Handler thread");
    }
}
