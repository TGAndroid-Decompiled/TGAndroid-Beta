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
public final class qgd implements wgd {
    public boolean E;
    public dp5 F;
    public boolean G;
    public boolean H;
    public final eh4 I;
    public final pt J;
    public final yx5 K;
    public final ygd a;
    public final ReentrantLock b;
    public final Context c;
    public final c65 d;
    public mv2 e;
    public int f;
    public int n;
    public fua w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList L = new ArrayList();

    public qgd(ygd ygdVar, eh4 eh4Var, pt ptVar, c65 c65Var, yx5 yx5Var, ReentrantLock reentrantLock, Context context) {
        this.a = ygdVar;
        this.I = eh4Var;
        this.J = ptVar;
        this.d = c65Var;
        this.K = yx5Var;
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
                ygd ygdVar = this.a;
                pt ptVar = ygdVar.f;
                this.n = ptVar.c;
                Iterator it = ((nt) ptVar.keySet()).iterator();
                while (it.hasNext()) {
                    yo yoVar = (yo) it.next();
                    if (ygdVar.i.containsKey(yoVar)) {
                        if (j()) {
                            c();
                        }
                    } else {
                        arrayList.add((w55) ptVar.get(yoVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.L.add(zgd.a.submit(new ngd(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    public final void c() {
        ygd ygdVar = this.a;
        ygdVar.a.lock();
        try {
            ygdVar.o.h();
            ygdVar.m = new kgd(ygdVar);
            ygdVar.m.x1();
            ygdVar.b.signalAll();
            ygdVar.a.unlock();
            zgd.a.execute(new xta(this, (byte) 19));
            fua fuaVar = this.w;
            if (fuaVar != null) {
                if (this.G) {
                    dp5 dp5Var = this.F;
                    z6f.h(dp5Var);
                    boolean z = this.H;
                    try {
                        yhd yhdVar = (yhd) fuaVar.k();
                        Integer num = fuaVar.I;
                        z6f.h(num);
                        int intValue = num.intValue();
                        Parcel c = yhdVar.c();
                        lhd.c(c, dp5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        yhdVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                h(false);
            }
            for (yo yoVar : ygdVar.i.keySet()) {
                w55 w55Var = (w55) ygdVar.f.get(yoVar);
                z6f.h(w55Var);
                w55Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            ygdVar.p.d(bundle);
        } catch (Throwable th) {
            ygdVar.a.unlock();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qgd.d(mv2, ap, boolean):void");
    }

    public final void e() {
        this.y = false;
        ygd ygdVar = this.a;
        ygdVar.o.G = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            yo yoVar = (yo) it.next();
            HashMap hashMap = ygdVar.i;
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
        ygd ygdVar = this.a;
        ygdVar.h();
        ygdVar.p.a(mv2Var);
    }

    @Override
    public final th0 g(th0 th0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void h(boolean z) {
        fua fuaVar = this.w;
        if (fuaVar != null) {
            if (fuaVar.q() && z) {
                try {
                    yhd yhdVar = (yhd) fuaVar.k();
                    Integer num = fuaVar.I;
                    z6f.h(num);
                    int intValue = num.intValue();
                    Parcel c = yhdVar.c();
                    c.writeInt(intValue);
                    yhdVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            fuaVar.c();
            z6f.h(this.I);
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
            tgd tgdVar = this.a.o;
            tgdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(tgdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(tgdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(tgdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) tgdVar.N.b).size());
            ghd ghdVar = tgdVar.d;
            if (ghdVar != null) {
                ghdVar.d("", null, printWriter, null);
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
        ygd ygdVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            tgd tgdVar = ygdVar.o;
            tgdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(tgdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(tgdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(tgdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) tgdVar.N.b).size());
            ghd ghdVar = tgdVar.d;
            if (ghdVar != null) {
                ghdVar.d("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            f(new mv2(8, null, null));
            return false;
        }
        mv2 mv2Var = this.e;
        if (mv2Var != null) {
            ygdVar.n = this.f;
            f(mv2Var);
            return false;
        }
        return true;
    }

    @Override
    public final void x1() {
        ygd ygdVar = this.a;
        HashMap hashMap = ygdVar.i;
        pt ptVar = ygdVar.f;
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
            w55 w55Var = (w55) ptVar.get(apVar.b);
            z6f.h(w55Var);
            boolean booleanValue = ((Boolean) ptVar2.get(apVar)).booleanValue();
            if (w55Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(apVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(w55Var, new lgd(this, apVar, booleanValue));
        }
        if (this.y) {
            eh4 eh4Var = this.I;
            z6f.h(eh4Var);
            yx5 yx5Var = this.K;
            z6f.h(yx5Var);
            tgd tgdVar = ygdVar.o;
            eh4Var.h = Integer.valueOf(System.identityHashCode(tgdVar));
            pgd pgdVar = new pgd(this);
            this.w = (fua) yx5Var.a(this.c, tgdVar.h, eh4Var, (hua) eh4Var.f, pgdVar, pgdVar);
        }
        this.n = ptVar.c;
        this.L.add(zgd.a.submit(new ngd(this, hashMap2, (byte) 0)));
    }

    @Override
    public final void a() {
    }
}
