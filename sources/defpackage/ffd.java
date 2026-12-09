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
public final class ffd implements lfd {
    public boolean E;
    public jo5 F;
    public boolean G;
    public boolean H;
    public final rg4 I;
    public final ot J;
    public final ex5 K;
    public final nfd a;
    public final ReentrantLock b;
    public final Context c;
    public final m55 d;
    public bv2 e;
    public int f;
    public int n;
    public dta w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList L = new ArrayList();

    public ffd(nfd nfdVar, rg4 rg4Var, ot otVar, m55 m55Var, ex5 ex5Var, ReentrantLock reentrantLock, Context context) {
        this.a = nfdVar;
        this.I = rg4Var;
        this.J = otVar;
        this.d = m55Var;
        this.K = ex5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final void G0(int i) {
        g(new bv2(8, null, null));
    }

    @Override
    public final void I(Bundle bundle) {
        if (i(1)) {
            if (bundle != null) {
                this.r.putAll(bundle);
            }
            if (j()) {
                d();
            }
        }
    }

    @Override
    public final void I1() {
        nfd nfdVar = this.a;
        HashMap hashMap = nfdVar.i;
        ot otVar = nfdVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.E = false;
        this.G = false;
        HashMap hashMap2 = new HashMap();
        ot otVar2 = this.J;
        Iterator it = ((mt) otVar2.keySet()).iterator();
        while (it.hasNext()) {
            zo zoVar = (zo) it.next();
            h55 h55Var = (h55) otVar.get(zoVar.b);
            o5f.h(h55Var);
            boolean booleanValue = ((Boolean) otVar2.get(zoVar)).booleanValue();
            if (h55Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(zoVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(h55Var, new afd(this, zoVar, booleanValue));
        }
        if (this.y) {
            rg4 rg4Var = this.I;
            o5f.h(rg4Var);
            ex5 ex5Var = this.K;
            o5f.h(ex5Var);
            ifd ifdVar = nfdVar.o;
            rg4Var.h = Integer.valueOf(System.identityHashCode(ifdVar));
            efd efdVar = new efd(this);
            this.w = (dta) ex5Var.a(this.c, ifdVar.h, rg4Var, (fta) rg4Var.f, efdVar, efdVar);
        }
        this.n = otVar.c;
        this.L.add(ofd.a.submit(new cfd(this, hashMap2, (byte) 0)));
    }

    public final void b() {
        if (this.n == 0) {
            if (!this.y || this.E) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                nfd nfdVar = this.a;
                ot otVar = nfdVar.f;
                this.n = otVar.c;
                Iterator it = ((mt) otVar.keySet()).iterator();
                while (it.hasNext()) {
                    xo xoVar = (xo) it.next();
                    if (nfdVar.i.containsKey(xoVar)) {
                        if (j()) {
                            d();
                        }
                    } else {
                        arrayList.add((h55) otVar.get(xoVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.L.add(ofd.a.submit(new cfd(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    @Override
    public final sh0 c(sh0 sh0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void d() {
        nfd nfdVar = this.a;
        nfdVar.a.lock();
        try {
            nfdVar.o.e();
            nfdVar.m = new zed(nfdVar);
            nfdVar.m.I1();
            nfdVar.b.signalAll();
            nfdVar.a.unlock();
            ofd.a.execute(new fsa(this, (byte) 20));
            dta dtaVar = this.w;
            if (dtaVar != null) {
                if (this.G) {
                    jo5 jo5Var = this.F;
                    o5f.h(jo5Var);
                    boolean z = this.H;
                    try {
                        ngd ngdVar = (ngd) dtaVar.k();
                        Integer num = dtaVar.I;
                        o5f.h(num);
                        int intValue = num.intValue();
                        Parcel c = ngdVar.c();
                        agd.c(c, jo5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        ngdVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                h(false);
            }
            for (xo xoVar : nfdVar.i.keySet()) {
                h55 h55Var = (h55) nfdVar.f.get(xoVar);
                o5f.h(h55Var);
                h55Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            nfdVar.p.g1(bundle);
        } catch (Throwable th) {
            nfdVar.a.unlock();
            throw th;
        }
    }

    public final void e(defpackage.bv2 r3, defpackage.zo r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ffd.e(bv2, zo, boolean):void");
    }

    public final void f() {
        this.y = false;
        nfd nfdVar = this.a;
        nfdVar.o.G = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            xo xoVar = (xo) it.next();
            HashMap hashMap = nfdVar.i;
            if (!hashMap.containsKey(xoVar)) {
                hashMap.put(xoVar, new bv2(17, null, null));
            }
        }
    }

    public final void g(bv2 bv2Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        h(!bv2Var.b());
        nfd nfdVar = this.a;
        nfdVar.h();
        nfdVar.p.v(bv2Var);
    }

    public final void h(boolean z) {
        dta dtaVar = this.w;
        if (dtaVar != null) {
            if (dtaVar.q() && z) {
                try {
                    ngd ngdVar = (ngd) dtaVar.k();
                    Integer num = dtaVar.I;
                    o5f.h(num);
                    int intValue = num.intValue();
                    Parcel c = ngdVar.c();
                    c.writeInt(intValue);
                    ngdVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            dtaVar.c();
            o5f.h(this.I);
            this.F = null;
        }
    }

    @Override
    public final boolean h1() {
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

    public final boolean i(int i) {
        String str;
        if (this.h != i) {
            ifd ifdVar = this.a.o;
            ifdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(ifdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(ifdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(ifdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) ifdVar.N.b).size());
            vfd vfdVar = ifdVar.d;
            if (vfdVar != null) {
                vfdVar.e("", null, printWriter, null);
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
            g(new bv2(8, null, null));
            return false;
        }
        return true;
    }

    public final boolean j() {
        nfd nfdVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            ifd ifdVar = nfdVar.o;
            ifdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(ifdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(ifdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(ifdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) ifdVar.N.b).size());
            vfd vfdVar = ifdVar.d;
            if (vfdVar != null) {
                vfdVar.e("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            g(new bv2(8, null, null));
            return false;
        }
        bv2 bv2Var = this.e;
        if (bv2Var != null) {
            nfdVar.n = this.f;
            g(bv2Var);
            return false;
        }
        return true;
    }

    @Override
    public final void s1(bv2 bv2Var, zo zoVar, boolean z) {
        if (i(1)) {
            e(bv2Var, zoVar, z);
            if (j()) {
                d();
            }
        }
    }

    @Override
    public final void a() {
    }
}
