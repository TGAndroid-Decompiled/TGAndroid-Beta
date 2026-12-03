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
public final class rcd implements xcd {
    public boolean E;
    public sm5 F;
    public boolean G;
    public boolean H;
    public final ag4 I;
    public final ct J;
    public final nv5 K;
    public final zcd a;
    public final ReentrantLock b;
    public final Context c;
    public final u35 d;
    public su2 e;
    public int f;
    public int n;
    public oqa w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList L = new ArrayList();

    public rcd(zcd zcdVar, ag4 ag4Var, ct ctVar, u35 u35Var, nv5 nv5Var, ReentrantLock reentrantLock, Context context) {
        this.a = zcdVar;
        this.I = ag4Var;
        this.J = ctVar;
        this.d = u35Var;
        this.K = nv5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final void F0(int i) {
        g(new su2(8, null, null));
    }

    @Override
    public final void H1() {
        zcd zcdVar = this.a;
        HashMap hashMap = zcdVar.i;
        ct ctVar = zcdVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.E = false;
        this.G = false;
        HashMap hashMap2 = new HashMap();
        ct ctVar2 = this.J;
        Iterator it = ((at) ctVar2.keySet()).iterator();
        while (it.hasNext()) {
            no noVar = (no) it.next();
            o35 o35Var = (o35) ctVar.get(noVar.b);
            u2f.h(o35Var);
            boolean booleanValue = ((Boolean) ctVar2.get(noVar)).booleanValue();
            if (o35Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(noVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(o35Var, new mcd(this, noVar, booleanValue));
        }
        if (this.y) {
            ag4 ag4Var = this.I;
            u2f.h(ag4Var);
            nv5 nv5Var = this.K;
            u2f.h(nv5Var);
            ucd ucdVar = zcdVar.o;
            ag4Var.h = Integer.valueOf(System.identityHashCode(ucdVar));
            qcd qcdVar = new qcd(this);
            this.w = (oqa) nv5Var.a(this.c, ucdVar.h, ag4Var, (qqa) ag4Var.f, qcdVar, qcdVar);
        }
        this.n = ctVar.c;
        this.L.add(add.a.submit(new ocd(this, hashMap2, (byte) 0)));
    }

    @Override
    public final void J(Bundle bundle) {
        if (i(1)) {
            if (bundle != null) {
                this.r.putAll(bundle);
            }
            if (j()) {
                d();
            }
        }
    }

    public final void b() {
        if (this.n == 0) {
            if (!this.y || this.E) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                zcd zcdVar = this.a;
                ct ctVar = zcdVar.f;
                this.n = ctVar.c;
                Iterator it = ((at) ctVar.keySet()).iterator();
                while (it.hasNext()) {
                    lo loVar = (lo) it.next();
                    if (zcdVar.i.containsKey(loVar)) {
                        if (j()) {
                            d();
                        }
                    } else {
                        arrayList.add((o35) ctVar.get(loVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.L.add(add.a.submit(new ocd(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    @Override
    public final ih0 c(ih0 ih0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void d() {
        zcd zcdVar = this.a;
        zcdVar.a.lock();
        try {
            zcdVar.o.e();
            zcdVar.m = new lcd(zcdVar);
            zcdVar.m.H1();
            zcdVar.b.signalAll();
            zcdVar.a.unlock();
            add.a.execute(new ppa(this, (byte) 21));
            oqa oqaVar = this.w;
            if (oqaVar != null) {
                if (this.G) {
                    sm5 sm5Var = this.F;
                    u2f.h(sm5Var);
                    boolean z = this.H;
                    try {
                        zdd zddVar = (zdd) oqaVar.k();
                        Integer num = oqaVar.I;
                        u2f.h(num);
                        int intValue = num.intValue();
                        Parcel c = zddVar.c();
                        mdd.c(c, sm5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        zddVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                h(false);
            }
            for (lo loVar : zcdVar.i.keySet()) {
                o35 o35Var = (o35) zcdVar.f.get(loVar);
                u2f.h(o35Var);
                o35Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            zcdVar.p.g1(bundle);
        } catch (Throwable th) {
            zcdVar.a.unlock();
            throw th;
        }
    }

    public final void e(defpackage.su2 r3, defpackage.no r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rcd.e(su2, no, boolean):void");
    }

    public final void f() {
        this.y = false;
        zcd zcdVar = this.a;
        zcdVar.o.G = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            lo loVar = (lo) it.next();
            HashMap hashMap = zcdVar.i;
            if (!hashMap.containsKey(loVar)) {
                hashMap.put(loVar, new su2(17, null, null));
            }
        }
    }

    public final void g(su2 su2Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        h(!su2Var.b());
        zcd zcdVar = this.a;
        zcdVar.h();
        zcdVar.p.f(su2Var);
    }

    public final void h(boolean z) {
        oqa oqaVar = this.w;
        if (oqaVar != null) {
            if (oqaVar.q() && z) {
                try {
                    zdd zddVar = (zdd) oqaVar.k();
                    Integer num = oqaVar.I;
                    u2f.h(num);
                    int intValue = num.intValue();
                    Parcel c = zddVar.c();
                    c.writeInt(intValue);
                    zddVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            oqaVar.c();
            u2f.h(this.I);
            this.F = null;
        }
    }

    public final boolean i(int i) {
        String str;
        if (this.h != i) {
            ucd ucdVar = this.a.o;
            ucdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(ucdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(ucdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(ucdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) ucdVar.N.b).size());
            hdd hddVar = ucdVar.d;
            if (hddVar != null) {
                hddVar.e("", null, printWriter, null);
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
            g(new su2(8, null, null));
            return false;
        }
        return true;
    }

    public final boolean j() {
        zcd zcdVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            ucd ucdVar = zcdVar.o;
            ucdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(ucdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(ucdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(ucdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) ucdVar.N.b).size());
            hdd hddVar = ucdVar.d;
            if (hddVar != null) {
                hddVar.e("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            g(new su2(8, null, null));
            return false;
        }
        su2 su2Var = this.e;
        if (su2Var != null) {
            zcdVar.n = this.f;
            g(su2Var);
            return false;
        }
        return true;
    }

    @Override
    public final boolean m1() {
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

    @Override
    public final void x1(su2 su2Var, no noVar, boolean z) {
        if (i(1)) {
            e(su2Var, noVar, z);
            if (j()) {
                d();
            }
        }
    }

    @Override
    public final void a() {
    }
}
