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
public final class usd implements atd {
    public boolean H;
    public dv5 I;
    public boolean J;
    public boolean K;
    public final yl4 L;
    public final ru M;
    public final k46 N;
    public final ctd a;
    public final ReentrantLock b;
    public final Context c;
    public final ac5 d;
    public tx2 e;
    public int f;
    public int n;
    public t2b w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList O = new ArrayList();

    public usd(ctd ctdVar, yl4 yl4Var, ru ruVar, ac5 ac5Var, k46 k46Var, ReentrantLock reentrantLock, Context context) {
        this.a = ctdVar;
        this.L = yl4Var;
        this.M = ruVar;
        this.d = ac5Var;
        this.N = k46Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final void E(int i) {
        h(new tx2(8, null, null));
    }

    @Override
    public final boolean Q() {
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
    public final void V(tx2 tx2Var, bq bqVar, boolean z) {
        if (j(1)) {
            f(tx2Var, bqVar, z);
            if (k()) {
                d();
            }
        }
    }

    @Override
    public final void X() {
        ctd ctdVar = this.a;
        HashMap hashMap = ctdVar.i;
        ru ruVar = ctdVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.H = false;
        this.J = false;
        HashMap hashMap2 = new HashMap();
        ru ruVar2 = this.M;
        Iterator it = ((pu) ruVar2.keySet()).iterator();
        while (it.hasNext()) {
            bq bqVar = (bq) it.next();
            vb5 vb5Var = (vb5) ruVar.get(bqVar.b);
            rjf.h(vb5Var);
            boolean booleanValue = ((Boolean) ruVar2.get(bqVar)).booleanValue();
            if (vb5Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(bqVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(vb5Var, new psd(this, bqVar, booleanValue));
        }
        if (this.y) {
            yl4 yl4Var = this.L;
            rjf.h(yl4Var);
            k46 k46Var = this.N;
            rjf.h(k46Var);
            xsd xsdVar = ctdVar.o;
            yl4Var.h = Integer.valueOf(System.identityHashCode(xsdVar));
            tsd tsdVar = new tsd(this);
            this.w = (t2b) k46Var.a(this.c, xsdVar.h, yl4Var, (v2b) yl4Var.f, tsdVar, tsdVar);
        }
        this.n = ruVar.c;
        this.O.add(dtd.a.submit(new rsd(this, hashMap2, (byte) 0)));
    }

    public final void a() {
        if (this.n == 0) {
            if (!this.y || this.H) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                ctd ctdVar = this.a;
                ru ruVar = ctdVar.f;
                this.n = ruVar.c;
                Iterator it = ((pu) ruVar.keySet()).iterator();
                while (it.hasNext()) {
                    zp zpVar = (zp) it.next();
                    if (ctdVar.i.containsKey(zpVar)) {
                        if (k()) {
                            d();
                        }
                    } else {
                        arrayList.add((vb5) ruVar.get(zpVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.O.add(dtd.a.submit(new rsd(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    @Override
    public final fj0 c(fj0 fj0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void d() {
        ctd ctdVar = this.a;
        ctdVar.a.lock();
        try {
            ctdVar.o.e();
            ctdVar.m = new osd(ctdVar);
            ctdVar.m.X();
            ctdVar.b.signalAll();
            ctdVar.a.unlock();
            dtd.a.execute(new l2b(this, (byte) 21));
            t2b t2bVar = this.w;
            if (t2bVar != null) {
                if (this.J) {
                    dv5 dv5Var = this.I;
                    rjf.h(dv5Var);
                    boolean z = this.K;
                    try {
                        cud cudVar = (cud) t2bVar.k();
                        Integer num = t2bVar.I;
                        rjf.h(num);
                        int intValue = num.intValue();
                        Parcel c = cudVar.c();
                        ptd.c(c, dv5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        cudVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                i(false);
            }
            for (zp zpVar : ctdVar.i.keySet()) {
                vb5 vb5Var = (vb5) ctdVar.f.get(zpVar);
                rjf.h(vb5Var);
                vb5Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            ctdVar.p.O(bundle);
        } catch (Throwable th) {
            ctdVar.a.unlock();
            throw th;
        }
    }

    @Override
    public final void e(Bundle bundle) {
        if (j(1)) {
            if (bundle != null) {
                this.r.putAll(bundle);
            }
            if (k()) {
                d();
            }
        }
    }

    public final void f(defpackage.tx2 r3, defpackage.bq r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.usd.f(tx2, bq, boolean):void");
    }

    public final void g() {
        this.y = false;
        ctd ctdVar = this.a;
        ctdVar.o.J = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            zp zpVar = (zp) it.next();
            HashMap hashMap = ctdVar.i;
            if (!hashMap.containsKey(zpVar)) {
                hashMap.put(zpVar, new tx2(17, null, null));
            }
        }
    }

    public final void h(tx2 tx2Var) {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        i(!tx2Var.b());
        ctd ctdVar = this.a;
        ctdVar.h();
        ctdVar.p.f(tx2Var);
    }

    public final void i(boolean z) {
        t2b t2bVar = this.w;
        if (t2bVar != null) {
            if (t2bVar.q() && z) {
                try {
                    cud cudVar = (cud) t2bVar.k();
                    Integer num = t2bVar.I;
                    rjf.h(num);
                    int intValue = num.intValue();
                    Parcel c = cudVar.c();
                    c.writeInt(intValue);
                    cudVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            t2bVar.c();
            rjf.h(this.L);
            this.I = null;
        }
    }

    public final boolean j(int i) {
        String str;
        if (this.h != i) {
            xsd xsdVar = this.a.o;
            xsdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(xsdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(xsdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(xsdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) xsdVar.Q.b).size());
            ktd ktdVar = xsdVar.d;
            if (ktdVar != null) {
                ktdVar.e("", null, printWriter, null);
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
            h(new tx2(8, null, null));
            return false;
        }
        return true;
    }

    public final boolean k() {
        ctd ctdVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            xsd xsdVar = ctdVar.o;
            xsdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(xsdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(xsdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(xsdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) xsdVar.Q.b).size());
            ktd ktdVar = xsdVar.d;
            if (ktdVar != null) {
                ktdVar.e("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            h(new tx2(8, null, null));
            return false;
        }
        tx2 tx2Var = this.e;
        if (tx2Var != null) {
            ctdVar.n = this.f;
            h(tx2Var);
            return false;
        }
        return true;
    }

    @Override
    public final void b() {
    }
}
