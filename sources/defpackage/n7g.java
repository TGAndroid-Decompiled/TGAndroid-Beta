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
public final class n7g implements t7g {
    public boolean H;
    public lp5 I;
    public boolean J;
    public boolean K;
    public final bi4 L;
    public final bu M;
    public final sy5 N;
    public final v7g a;
    public final ReentrantLock b;
    public final Context c;
    public final w75 d;
    public wu2 e;
    public int f;
    public int n;
    public gua w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList O = new ArrayList();

    public n7g(v7g v7gVar, bi4 bi4Var, bu buVar, w75 w75Var, sy5 sy5Var, ReentrantLock reentrantLock, Context context) {
        this.a = v7gVar;
        this.L = bi4Var;
        this.M = buVar;
        this.d = w75Var;
        this.N = sy5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final void M(int i) {
        g(new wu2(8, null, null));
    }

    public final void a() {
        if (this.n == 0) {
            if (!this.y || this.H) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                v7g v7gVar = this.a;
                bu buVar = v7gVar.f;
                this.n = buVar.c;
                Iterator it = ((zt) buVar.keySet()).iterator();
                while (it.hasNext()) {
                    kp kpVar = (kp) it.next();
                    if (v7gVar.i.containsKey(kpVar)) {
                        if (k()) {
                            b();
                        }
                    } else {
                        arrayList.add((q75) buVar.get(kpVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.O.add(w7g.a.submit(new k7g(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    public final void b() {
        v7g v7gVar = this.a;
        v7gVar.a.lock();
        try {
            v7gVar.o.e();
            v7gVar.m = new h7g(v7gVar);
            v7gVar.m.q0();
            v7gVar.b.signalAll();
            v7gVar.a.unlock();
            w7g.a.execute(new oca(this, (byte) 25));
            gua guaVar = this.w;
            if (guaVar != null) {
                if (this.J) {
                    lp5 lp5Var = this.I;
                    ryh.h(lp5Var);
                    boolean z = this.K;
                    try {
                        v8g v8gVar = (v8g) guaVar.k();
                        Integer num = guaVar.I;
                        ryh.h(num);
                        int intValue = num.intValue();
                        Parcel c = v8gVar.c();
                        i8g.c(c, lp5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        v8gVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                h(false);
            }
            for (kp kpVar : v7gVar.i.keySet()) {
                q75 q75Var = (q75) v7gVar.f.get(kpVar);
                ryh.h(q75Var);
                q75Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            v7gVar.p.V(bundle);
        } catch (Throwable th) {
            v7gVar.a.unlock();
            throw th;
        }
    }

    public final void c(defpackage.wu2 r3, defpackage.mp r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n7g.c(wu2, mp, boolean):void");
    }

    @Override
    public final ji0 e(ji0 ji0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void f() {
        this.y = false;
        v7g v7gVar = this.a;
        v7gVar.o.J = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            kp kpVar = (kp) it.next();
            HashMap hashMap = v7gVar.i;
            if (!hashMap.containsKey(kpVar)) {
                hashMap.put(kpVar, new wu2(17, null, null));
            }
        }
    }

    public final void g(wu2 wu2Var) {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        h(!wu2Var.b());
        v7g v7gVar = this.a;
        v7gVar.h();
        v7gVar.p.h(wu2Var);
    }

    public final void h(boolean z) {
        gua guaVar = this.w;
        if (guaVar != null) {
            if (guaVar.q() && z) {
                try {
                    v8g v8gVar = (v8g) guaVar.k();
                    Integer num = guaVar.I;
                    ryh.h(num);
                    int intValue = num.intValue();
                    Parcel c = v8gVar.c();
                    c.writeInt(intValue);
                    v8gVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            guaVar.c();
            ryh.h(this.L);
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
            q7g q7gVar = this.a.o;
            q7gVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(q7gVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(q7gVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(q7gVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) q7gVar.Q.b).size());
            d8g d8gVar = q7gVar.d;
            if (d8gVar != null) {
                d8gVar.c("", null, printWriter, null);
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
            g(new wu2(8, null, null));
            return false;
        }
        return true;
    }

    public final boolean k() {
        v7g v7gVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            q7g q7gVar = v7gVar.o;
            q7gVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(q7gVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(q7gVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(q7gVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) q7gVar.Q.b).size());
            d8g d8gVar = q7gVar.d;
            if (d8gVar != null) {
                d8gVar.c("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            g(new wu2(8, null, null));
            return false;
        }
        wu2 wu2Var = this.e;
        if (wu2Var != null) {
            v7gVar.n = this.f;
            g(wu2Var);
            return false;
        }
        return true;
    }

    @Override
    public final boolean k0() {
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

    @Override
    public final void p0(wu2 wu2Var, mp mpVar, boolean z) {
        if (j(1)) {
            c(wu2Var, mpVar, z);
            if (k()) {
                b();
            }
        }
    }

    @Override
    public final void q0() {
        v7g v7gVar = this.a;
        HashMap hashMap = v7gVar.i;
        bu buVar = v7gVar.f;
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
            q75 q75Var = (q75) buVar.get(mpVar.b);
            ryh.h(q75Var);
            boolean booleanValue = ((Boolean) buVar2.get(mpVar)).booleanValue();
            if (q75Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(mpVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(q75Var, new i7g(this, mpVar, booleanValue));
        }
        if (this.y) {
            bi4 bi4Var = this.L;
            ryh.h(bi4Var);
            sy5 sy5Var = this.N;
            ryh.h(sy5Var);
            q7g q7gVar = v7gVar.o;
            bi4Var.h = Integer.valueOf(System.identityHashCode(q7gVar));
            m7g m7gVar = new m7g(this);
            this.w = (gua) sy5Var.a(this.c, q7gVar.h, bi4Var, (iua) bi4Var.f, m7gVar, m7gVar);
        }
        this.n = buVar.c;
        this.O.add(w7g.a.submit(new k7g(this, hashMap2, (byte) 0)));
    }

    @Override
    public final void d() {
    }
}
