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
public final class j9d implements p9d {
    public boolean E;
    public qk5 F;
    public boolean G;
    public boolean H;
    public final q0c I;
    public final qt J;
    public final mt5 K;
    public final r9d a;
    public final ReentrantLock b;
    public final Context c;
    public final b25 d;
    public cu2 e;
    public int f;
    public int n;
    public sna w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList L = new ArrayList();

    public j9d(r9d r9dVar, q0c q0cVar, qt qtVar, b25 b25Var, mt5 mt5Var, ReentrantLock reentrantLock, Context context) {
        this.a = r9dVar;
        this.I = q0cVar;
        this.J = qtVar;
        this.d = b25Var;
        this.K = mt5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final void F0(int i) {
        g(new cu2(8, null, null));
    }

    @Override
    public final void H1() {
        r9d r9dVar = this.a;
        HashMap hashMap = r9dVar.i;
        qt qtVar = r9dVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.E = false;
        this.G = false;
        HashMap hashMap2 = new HashMap();
        qt qtVar2 = this.J;
        Iterator it = ((ot) qtVar2.keySet()).iterator();
        while (it.hasNext()) {
            ap apVar = (ap) it.next();
            w15 w15Var = (w15) qtVar.get(apVar.b);
            hze.h(w15Var);
            boolean booleanValue = ((Boolean) qtVar2.get(apVar)).booleanValue();
            if (w15Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(apVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(w15Var, new e9d(this, apVar, booleanValue));
        }
        if (this.y) {
            q0c q0cVar = this.I;
            hze.h(q0cVar);
            mt5 mt5Var = this.K;
            hze.h(mt5Var);
            m9d m9dVar = r9dVar.o;
            q0cVar.h = Integer.valueOf(System.identityHashCode(m9dVar));
            i9d i9dVar = new i9d(this);
            this.w = (sna) mt5Var.a(this.c, m9dVar.h, q0cVar, (una) q0cVar.f, i9dVar, i9dVar);
        }
        this.n = qtVar.c;
        this.L.add(s9d.a.submit(new g9d(this, hashMap2, (byte) 0)));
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
                r9d r9dVar = this.a;
                qt qtVar = r9dVar.f;
                this.n = qtVar.c;
                Iterator it = ((ot) qtVar.keySet()).iterator();
                while (it.hasNext()) {
                    yo yoVar = (yo) it.next();
                    if (r9dVar.i.containsKey(yoVar)) {
                        if (j()) {
                            d();
                        }
                    } else {
                        arrayList.add((w15) qtVar.get(yoVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.L.add(s9d.a.submit(new g9d(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    @Override
    public final kh0 c(kh0 kh0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void d() {
        r9d r9dVar = this.a;
        r9dVar.a.lock();
        try {
            r9dVar.o.e();
            r9dVar.m = new d9d(r9dVar);
            r9dVar.m.H1();
            r9dVar.b.signalAll();
            r9dVar.a.unlock();
            s9d.a.execute(new mpa(this, (byte) 19));
            sna snaVar = this.w;
            if (snaVar != null) {
                if (this.G) {
                    qk5 qk5Var = this.F;
                    hze.h(qk5Var);
                    boolean z = this.H;
                    try {
                        rad radVar = (rad) snaVar.k();
                        Integer num = snaVar.I;
                        hze.h(num);
                        int intValue = num.intValue();
                        Parcel c = radVar.c();
                        ead.c(c, qk5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        radVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                h(false);
            }
            for (yo yoVar : r9dVar.i.keySet()) {
                w15 w15Var = (w15) r9dVar.f.get(yoVar);
                hze.h(w15Var);
                w15Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            r9dVar.p.g1(bundle);
        } catch (Throwable th) {
            r9dVar.a.unlock();
            throw th;
        }
    }

    public final void e(defpackage.cu2 r3, defpackage.ap r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j9d.e(cu2, ap, boolean):void");
    }

    public final void f() {
        this.y = false;
        r9d r9dVar = this.a;
        r9dVar.o.G = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            yo yoVar = (yo) it.next();
            HashMap hashMap = r9dVar.i;
            if (!hashMap.containsKey(yoVar)) {
                hashMap.put(yoVar, new cu2(17, null, null));
            }
        }
    }

    public final void g(cu2 cu2Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        h(!cu2Var.b());
        r9d r9dVar = this.a;
        r9dVar.h();
        r9dVar.p.v(cu2Var);
    }

    public final void h(boolean z) {
        sna snaVar = this.w;
        if (snaVar != null) {
            if (snaVar.q() && z) {
                try {
                    rad radVar = (rad) snaVar.k();
                    Integer num = snaVar.I;
                    hze.h(num);
                    int intValue = num.intValue();
                    Parcel c = radVar.c();
                    c.writeInt(intValue);
                    radVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            snaVar.c();
            hze.h(this.I);
            this.F = null;
        }
    }

    public final boolean i(int i) {
        String str;
        if (this.h != i) {
            m9d m9dVar = this.a.o;
            m9dVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(m9dVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(m9dVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(m9dVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) m9dVar.N.b).size());
            z9d z9dVar = m9dVar.d;
            if (z9dVar != null) {
                z9dVar.e("", null, printWriter, null);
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
            g(new cu2(8, null, null));
            return false;
        }
        return true;
    }

    public final boolean j() {
        r9d r9dVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            m9d m9dVar = r9dVar.o;
            m9dVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(m9dVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(m9dVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(m9dVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) m9dVar.N.b).size());
            z9d z9dVar = m9dVar.d;
            if (z9dVar != null) {
                z9dVar.e("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            g(new cu2(8, null, null));
            return false;
        }
        cu2 cu2Var = this.e;
        if (cu2Var != null) {
            r9dVar.n = this.f;
            g(cu2Var);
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
    public final void x1(cu2 cu2Var, ap apVar, boolean z) {
        if (i(1)) {
            e(cu2Var, apVar, z);
            if (j()) {
                d();
            }
        }
    }

    @Override
    public final void a() {
    }
}
