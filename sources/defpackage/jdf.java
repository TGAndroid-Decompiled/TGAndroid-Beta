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
public final class jdf implements pdf {
    public boolean H;
    public yu5 I;
    public boolean J;
    public boolean K;
    public final tl4 L;
    public final pu M;
    public final f46 N;
    public final rdf a;
    public final ReentrantLock b;
    public final Context c;
    public final xb5 d;
    public nx2 e;
    public int f;
    public int n;
    public l3b w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList O = new ArrayList();

    public jdf(rdf rdfVar, tl4 tl4Var, pu puVar, xb5 xb5Var, f46 f46Var, ReentrantLock reentrantLock, Context context) {
        this.a = rdfVar;
        this.L = tl4Var;
        this.M = puVar;
        this.d = xb5Var;
        this.N = f46Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final void A(nx2 nx2Var, zp zpVar, boolean z) {
        if (k(1)) {
            e(nx2Var, zpVar, z);
            if (l()) {
                d();
            }
        }
    }

    @Override
    public final void B() {
        rdf rdfVar = this.a;
        HashMap hashMap = rdfVar.i;
        pu puVar = rdfVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.H = false;
        this.J = false;
        HashMap hashMap2 = new HashMap();
        pu puVar2 = this.M;
        Iterator it = ((nu) puVar2.keySet()).iterator();
        while (it.hasNext()) {
            zp zpVar = (zp) it.next();
            sb5 sb5Var = (sb5) puVar.get(zpVar.b);
            g4h.h(sb5Var);
            boolean booleanValue = ((Boolean) puVar2.get(zpVar)).booleanValue();
            if (sb5Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(zpVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(sb5Var, new edf(this, zpVar, booleanValue));
        }
        if (this.y) {
            tl4 tl4Var = this.L;
            g4h.h(tl4Var);
            f46 f46Var = this.N;
            g4h.h(f46Var);
            mdf mdfVar = rdfVar.o;
            tl4Var.h = Integer.valueOf(System.identityHashCode(mdfVar));
            idf idfVar = new idf(this);
            this.w = (l3b) f46Var.a(this.c, mdfVar.h, tl4Var, (n3b) tl4Var.f, idfVar, idfVar);
        }
        this.n = puVar.c;
        this.O.add(sdf.a.submit(new gdf(this, hashMap2, (byte) 0)));
    }

    @Override
    public final cj0 b(cj0 cj0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void c() {
        if (this.n == 0) {
            if (!this.y || this.H) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                rdf rdfVar = this.a;
                pu puVar = rdfVar.f;
                this.n = puVar.c;
                Iterator it = ((nu) puVar.keySet()).iterator();
                while (it.hasNext()) {
                    xp xpVar = (xp) it.next();
                    if (rdfVar.i.containsKey(xpVar)) {
                        if (l()) {
                            d();
                        }
                    } else {
                        arrayList.add((sb5) puVar.get(xpVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.O.add(sdf.a.submit(new gdf(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    public final void d() {
        rdf rdfVar = this.a;
        rdfVar.a.lock();
        try {
            rdfVar.o.f();
            rdfVar.m = new ddf(rdfVar);
            rdfVar.m.B();
            rdfVar.b.signalAll();
            rdfVar.a.unlock();
            sdf.a.execute(new d3b(this, (byte) 21));
            l3b l3bVar = this.w;
            if (l3bVar != null) {
                if (this.J) {
                    yu5 yu5Var = this.I;
                    g4h.h(yu5Var);
                    boolean z = this.K;
                    try {
                        ref refVar = (ref) l3bVar.k();
                        Integer num = l3bVar.I;
                        g4h.h(num);
                        int intValue = num.intValue();
                        Parcel c = refVar.c();
                        eef.c(c, yu5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        refVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                i(false);
            }
            for (xp xpVar : rdfVar.i.keySet()) {
                sb5 sb5Var = (sb5) rdfVar.f.get(xpVar);
                g4h.h(sb5Var);
                sb5Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            rdfVar.p.M(bundle);
        } catch (Throwable th) {
            rdfVar.a.unlock();
            throw th;
        }
    }

    public final void e(defpackage.nx2 r3, defpackage.zp r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jdf.e(nx2, zp, boolean):void");
    }

    @Override
    public final void f(Bundle bundle) {
        if (k(1)) {
            if (bundle != null) {
                this.r.putAll(bundle);
            }
            if (l()) {
                d();
            }
        }
    }

    public final void g() {
        this.y = false;
        rdf rdfVar = this.a;
        rdfVar.o.J = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            xp xpVar = (xp) it.next();
            HashMap hashMap = rdfVar.i;
            if (!hashMap.containsKey(xpVar)) {
                hashMap.put(xpVar, new nx2(17, null, null));
            }
        }
    }

    public final void h(nx2 nx2Var) {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        i(!nx2Var.b());
        rdf rdfVar = this.a;
        rdfVar.h();
        rdfVar.p.e(nx2Var);
    }

    public final void i(boolean z) {
        l3b l3bVar = this.w;
        if (l3bVar != null) {
            if (l3bVar.q() && z) {
                try {
                    ref refVar = (ref) l3bVar.k();
                    Integer num = l3bVar.I;
                    g4h.h(num);
                    int intValue = num.intValue();
                    Parcel c = refVar.c();
                    c.writeInt(intValue);
                    refVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            l3bVar.c();
            g4h.h(this.L);
            this.I = null;
        }
    }

    @Override
    public final void j(int i) {
        h(new nx2(8, null, null));
    }

    public final boolean k(int i) {
        String str;
        if (this.h != i) {
            mdf mdfVar = this.a.o;
            mdfVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(mdfVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(mdfVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(mdfVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) mdfVar.Q.b).size());
            zdf zdfVar = mdfVar.d;
            if (zdfVar != null) {
                zdfVar.e("", null, printWriter, null);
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
            h(new nx2(8, null, null));
            return false;
        }
        return true;
    }

    public final boolean l() {
        rdf rdfVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            mdf mdfVar = rdfVar.o;
            mdfVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(mdfVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(mdfVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(mdfVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) mdfVar.Q.b).size());
            zdf zdfVar = mdfVar.d;
            if (zdfVar != null) {
                zdfVar.e("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            h(new nx2(8, null, null));
            return false;
        }
        nx2 nx2Var = this.e;
        if (nx2Var != null) {
            rdfVar.n = this.f;
            h(nx2Var);
            return false;
        }
        return true;
    }

    @Override
    public final boolean z() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        i(true);
        this.a.h();
        return true;
    }

    @Override
    public final void a() {
    }
}
