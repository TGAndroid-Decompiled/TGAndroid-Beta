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
public final class t3g implements z3g {
    public boolean H;
    public jp5 I;
    public boolean J;
    public boolean K;
    public final ai4 L;
    public final bu M;
    public final ry5 N;
    public final b4g a;
    public final ReentrantLock b;
    public final Context c;
    public final v75 d;
    public vu2 e;
    public int f;
    public int n;
    public nsa w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList O = new ArrayList();

    public t3g(b4g b4gVar, ai4 ai4Var, bu buVar, v75 v75Var, ry5 ry5Var, ReentrantLock reentrantLock, Context context) {
        this.a = b4gVar;
        this.L = ai4Var;
        this.M = buVar;
        this.d = v75Var;
        this.N = ry5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final void M(int i) {
        g(new vu2(8, null, null));
    }

    public final void a() {
        if (this.n == 0) {
            if (!this.y || this.H) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                b4g b4gVar = this.a;
                bu buVar = b4gVar.f;
                this.n = buVar.c;
                Iterator it = ((zt) buVar.keySet()).iterator();
                while (it.hasNext()) {
                    kp kpVar = (kp) it.next();
                    if (b4gVar.i.containsKey(kpVar)) {
                        if (k()) {
                            b();
                        }
                    } else {
                        arrayList.add((p75) buVar.get(kpVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.O.add(c4g.a.submit(new q3g(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    public final void b() {
        b4g b4gVar = this.a;
        b4gVar.a.lock();
        try {
            b4gVar.o.e();
            b4gVar.m = new n3g(b4gVar);
            b4gVar.m.q0();
            b4gVar.b.signalAll();
            b4gVar.a.unlock();
            c4g.a.execute(new uaa(this, (byte) 25));
            nsa nsaVar = this.w;
            if (nsaVar != null) {
                if (this.J) {
                    jp5 jp5Var = this.I;
                    dvh.h(jp5Var);
                    boolean z = this.K;
                    try {
                        b5g b5gVar = (b5g) nsaVar.k();
                        Integer num = nsaVar.I;
                        dvh.h(num);
                        int intValue = num.intValue();
                        Parcel c = b5gVar.c();
                        o4g.c(c, jp5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        b5gVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                h(false);
            }
            for (kp kpVar : b4gVar.i.keySet()) {
                p75 p75Var = (p75) b4gVar.f.get(kpVar);
                dvh.h(p75Var);
                p75Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            b4gVar.p.a0(bundle);
        } catch (Throwable th) {
            b4gVar.a.unlock();
            throw th;
        }
    }

    public final void c(defpackage.vu2 r3, defpackage.mp r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t3g.c(vu2, mp, boolean):void");
    }

    @Override
    public final ji0 e(ji0 ji0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void f() {
        this.y = false;
        b4g b4gVar = this.a;
        b4gVar.o.J = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            kp kpVar = (kp) it.next();
            HashMap hashMap = b4gVar.i;
            if (!hashMap.containsKey(kpVar)) {
                hashMap.put(kpVar, new vu2(17, null, null));
            }
        }
    }

    public final void g(vu2 vu2Var) {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        h(!vu2Var.b());
        b4g b4gVar = this.a;
        b4gVar.h();
        b4gVar.p.h(vu2Var);
    }

    public final void h(boolean z) {
        nsa nsaVar = this.w;
        if (nsaVar != null) {
            if (nsaVar.q() && z) {
                try {
                    b5g b5gVar = (b5g) nsaVar.k();
                    Integer num = nsaVar.I;
                    dvh.h(num);
                    int intValue = num.intValue();
                    Parcel c = b5gVar.c();
                    c.writeInt(intValue);
                    b5gVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            nsaVar.c();
            dvh.h(this.L);
            this.I = null;
        }
    }

    @Override
    public final void i(Bundle bundle) {
        if (j(1)) {
            if (bundle != null) {
                this.r.putAll(bundle);
            }
            if (k()) {
                b();
            }
        }
    }

    public final boolean j(int i) {
        String str;
        if (this.h != i) {
            w3g w3gVar = this.a.o;
            w3gVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(w3gVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(w3gVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(w3gVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) w3gVar.Q.b).size());
            j4g j4gVar = w3gVar.d;
            if (j4gVar != null) {
                j4gVar.c("", null, printWriter, null);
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
            g(new vu2(8, null, null));
            return false;
        }
        return true;
    }

    @Override
    public final boolean j0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        h(true);
        this.a.h();
        return true;
    }

    public final boolean k() {
        b4g b4gVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            w3g w3gVar = b4gVar.o;
            w3gVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(w3gVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(w3gVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(w3gVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) w3gVar.Q.b).size());
            j4g j4gVar = w3gVar.d;
            if (j4gVar != null) {
                j4gVar.c("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            g(new vu2(8, null, null));
            return false;
        }
        vu2 vu2Var = this.e;
        if (vu2Var != null) {
            b4gVar.n = this.f;
            g(vu2Var);
            return false;
        }
        return true;
    }

    @Override
    public final void p0(vu2 vu2Var, mp mpVar, boolean z) {
        if (j(1)) {
            c(vu2Var, mpVar, z);
            if (k()) {
                b();
            }
        }
    }

    @Override
    public final void q0() {
        b4g b4gVar = this.a;
        HashMap hashMap = b4gVar.i;
        bu buVar = b4gVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.H = false;
        this.J = false;
        HashMap hashMap2 = new HashMap();
        bu buVar2 = this.M;
        Iterator it = ((zt) buVar2.keySet()).iterator();
        while (it.hasNext()) {
            mp mpVar = (mp) it.next();
            p75 p75Var = (p75) buVar.get(mpVar.b);
            dvh.h(p75Var);
            boolean booleanValue = ((Boolean) buVar2.get(mpVar)).booleanValue();
            if (p75Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(mpVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(p75Var, new o3g(this, mpVar, booleanValue));
        }
        if (this.y) {
            ai4 ai4Var = this.L;
            dvh.h(ai4Var);
            ry5 ry5Var = this.N;
            dvh.h(ry5Var);
            w3g w3gVar = b4gVar.o;
            ai4Var.h = Integer.valueOf(System.identityHashCode(w3gVar));
            s3g s3gVar = new s3g(this);
            this.w = (nsa) ry5Var.a(this.c, w3gVar.h, ai4Var, (psa) ai4Var.f, s3gVar, s3gVar);
        }
        this.n = buVar.c;
        this.O.add(c4g.a.submit(new q3g(this, hashMap2, (byte) 0)));
    }

    @Override
    public final void d() {
    }
}
