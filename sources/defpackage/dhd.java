package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.ReentrantLock;
public final class dhd implements jhd {
    public boolean E;
    public ip5 F;
    public boolean G;
    public boolean H;
    public final hh4 I;
    public final pt J;
    public final dy5 K;
    public final lhd a;
    public final ReentrantLock b;
    public final Context c;
    public final h65 d;
    public mv2 e;
    public int f;
    public int n;
    public lua w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList L = new ArrayList();

    public dhd(lhd lhdVar, hh4 hh4Var, pt ptVar, h65 h65Var, dy5 dy5Var, ReentrantLock reentrantLock, Context context) {
        this.a = lhdVar;
        this.I = hh4Var;
        this.J = ptVar;
        this.d = h65Var;
        this.K = dy5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final void J0(int i) {
        f(new mv2(8, null, null));
    }

    @Override
    public final void O(Bundle bundle) {
        if (i(1)) {
            if (bundle != null) {
                this.r.putAll(bundle);
            }
            if (j()) {
                c();
            }
        }
    }

    public final void b() {
        if (this.n == 0) {
            if (!this.y || this.E) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                lhd lhdVar = this.a;
                pt ptVar = lhdVar.f;
                this.n = ptVar.c;
                Iterator it = ((nt) ptVar.keySet()).iterator();
                while (it.hasNext()) {
                    yo yoVar = (yo) it.next();
                    if (lhdVar.i.containsKey(yoVar)) {
                        if (j()) {
                            c();
                        }
                    } else {
                        arrayList.add((b65) ptVar.get(yoVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.L.add(mhd.a.submit(new ahd(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    public final void c() {
        lhd lhdVar = this.a;
        lhdVar.a.lock();
        try {
            lhdVar.o.h();
            lhdVar.m = new xgd(lhdVar);
            lhdVar.m.x1();
            lhdVar.b.signalAll();
            lhdVar.a.unlock();
            mhd.a.execute(new dua(this, (byte) 20));
            lua luaVar = this.w;
            if (luaVar != null) {
                if (this.G) {
                    ip5 ip5Var = this.F;
                    n7f.h(ip5Var);
                    boolean z = this.H;
                    try {
                        lid lidVar = (lid) luaVar.k();
                        Integer num = luaVar.I;
                        n7f.h(num);
                        int intValue = num.intValue();
                        Parcel c = lidVar.c();
                        yhd.c(c, ip5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        lidVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                h(false);
            }
            for (yo yoVar : lhdVar.i.keySet()) {
                b65 b65Var = (b65) lhdVar.f.get(yoVar);
                n7f.h(b65Var);
                b65Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            lhdVar.p.d(bundle);
        } catch (Throwable th) {
            lhdVar.a.unlock();
            throw th;
        }
    }

    @Override
    public final boolean c1() {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        h(true);
        this.a.h();
        return true;
    }

    public final void d(defpackage.mv2 r3, defpackage.ap r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dhd.d(mv2, ap, boolean):void");
    }

    public final void e() {
        this.y = false;
        lhd lhdVar = this.a;
        lhdVar.o.G = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            yo yoVar = (yo) it.next();
            HashMap hashMap = lhdVar.i;
            if (!hashMap.containsKey(yoVar)) {
                hashMap.put(yoVar, new mv2(17, null, null));
            }
        }
    }

    public final void f(mv2 mv2Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        h(!mv2Var.b());
        lhd lhdVar = this.a;
        lhdVar.h();
        lhdVar.p.a(mv2Var);
    }

    @Override
    public final th0 g(th0 th0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void h(boolean z) {
        lua luaVar = this.w;
        if (luaVar != null) {
            if (luaVar.q() && z) {
                try {
                    lid lidVar = (lid) luaVar.k();
                    Integer num = luaVar.I;
                    n7f.h(num);
                    int intValue = num.intValue();
                    Parcel c = lidVar.c();
                    c.writeInt(intValue);
                    lidVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            luaVar.c();
            n7f.h(this.I);
            this.F = null;
        }
    }

    @Override
    public final void h1(mv2 mv2Var, ap apVar, boolean z) {
        if (i(1)) {
            d(mv2Var, apVar, z);
            if (j()) {
                c();
            }
        }
    }

    public final boolean i(int i) {
        String str;
        if (this.h != i) {
            ghd ghdVar = this.a.o;
            ghdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(ghdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(ghdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(ghdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) ghdVar.N.b).size());
            thd thdVar = ghdVar.d;
            if (thdVar != null) {
                thdVar.d("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.w("GACConnecting", "Unexpected callback in ".concat(toString()));
            int i2 = this.n;
            StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
            sb.append("mRemainingConnections=");
            sb.append(i2);
            Log.w("GACConnecting", sb.toString());
            String str2 = "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
            if (!this.h) {
                str = "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
            } else {
                str = "STEP_GETTING_REMOTE_SERVICE";
            }
            if (i != 0) {
                str2 = "STEP_GETTING_REMOTE_SERVICE";
            }
            StringBuilder sb2 = new StringBuilder(str2.length() + str.length() + 70);
            sb2.append("GoogleApiClient connecting is in step ");
            sb2.append(str);
            sb2.append(" but received callback for step ");
            sb2.append(str2);
            Log.e("GACConnecting", sb2.toString(), new Exception());
            f(new mv2(8, null, null));
            return false;
        }
        return true;
    }

    public final boolean j() {
        lhd lhdVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            ghd ghdVar = lhdVar.o;
            ghdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(ghdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(ghdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(ghdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) ghdVar.N.b).size());
            thd thdVar = ghdVar.d;
            if (thdVar != null) {
                thdVar.d("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            f(new mv2(8, null, null));
            return false;
        }
        mv2 mv2Var = this.e;
        if (mv2Var != null) {
            lhdVar.n = this.f;
            f(mv2Var);
            return false;
        }
        return true;
    }

    @Override
    public final void x1() {
        lhd lhdVar = this.a;
        HashMap hashMap = lhdVar.i;
        pt ptVar = lhdVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.E = false;
        this.G = false;
        HashMap hashMap2 = new HashMap();
        pt ptVar2 = this.J;
        Iterator it = ((nt) ptVar2.keySet()).iterator();
        while (it.hasNext()) {
            ap apVar = (ap) it.next();
            b65 b65Var = (b65) ptVar.get(apVar.b);
            n7f.h(b65Var);
            boolean booleanValue = ((Boolean) ptVar2.get(apVar)).booleanValue();
            if (b65Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(apVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(b65Var, new ygd(this, apVar, booleanValue));
        }
        if (this.y) {
            hh4 hh4Var = this.I;
            n7f.h(hh4Var);
            dy5 dy5Var = this.K;
            n7f.h(dy5Var);
            ghd ghdVar = lhdVar.o;
            hh4Var.h = Integer.valueOf(System.identityHashCode(ghdVar));
            chd chdVar = new chd(this);
            this.w = (lua) dy5Var.a(this.c, ghdVar.h, hh4Var, (nua) hh4Var.f, chdVar, chdVar);
        }
        this.n = ptVar.c;
        this.L.add(mhd.a.submit(new ahd(this, hashMap2, (byte) 0)));
    }

    @Override
    public final void a() {
    }
}
