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
public final class dfg implements jfg {
    public boolean H;
    public fm5 I;
    public boolean J;
    public boolean K;
    public final xf4 L;
    public final cu M;
    public final iv5 N;
    public final lfg a;
    public final ReentrantLock b;
    public final Context c;
    public final b55 d;
    public gt2 e;
    public int f;
    public int n;
    public pna w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList O = new ArrayList();

    public dfg(lfg lfgVar, xf4 xf4Var, cu cuVar, b55 b55Var, iv5 iv5Var, ReentrantLock reentrantLock, Context context) {
        this.a = lfgVar;
        this.L = xf4Var;
        this.M = cuVar;
        this.d = b55Var;
        this.N = iv5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final void A0(gt2 gt2Var, op opVar, boolean z) {
        if (i(1)) {
            c(gt2Var, opVar, z);
            if (j()) {
                b();
            }
        }
    }

    @Override
    public final void C0() {
        lfg lfgVar = this.a;
        HashMap hashMap = lfgVar.i;
        cu cuVar = lfgVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.H = false;
        this.J = false;
        HashMap hashMap2 = new HashMap();
        cu cuVar2 = this.M;
        Iterator it = ((au) cuVar2.keySet()).iterator();
        while (it.hasNext()) {
            op opVar = (op) it.next();
            w45 w45Var = (w45) cuVar.get(opVar.b);
            z6i.h(w45Var);
            boolean booleanValue = ((Boolean) cuVar2.get(opVar)).booleanValue();
            if (w45Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(opVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(w45Var, new yeg(this, opVar, booleanValue));
        }
        if (this.y) {
            xf4 xf4Var = this.L;
            z6i.h(xf4Var);
            iv5 iv5Var = this.N;
            z6i.h(iv5Var);
            gfg gfgVar = lfgVar.o;
            xf4Var.h = Integer.valueOf(System.identityHashCode(gfgVar));
            cfg cfgVar = new cfg(this);
            this.w = (pna) iv5Var.a(this.c, gfgVar.h, xf4Var, (rna) xf4Var.f, cfgVar, cfgVar);
        }
        this.n = cuVar.c;
        this.O.add(mfg.a.submit(new afg(this, hashMap2, (byte) 0)));
    }

    public final void a() {
        if (this.n == 0) {
            if (!this.y || this.H) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                lfg lfgVar = this.a;
                cu cuVar = lfgVar.f;
                this.n = cuVar.c;
                Iterator it = ((au) cuVar.keySet()).iterator();
                while (it.hasNext()) {
                    mp mpVar = (mp) it.next();
                    if (lfgVar.i.containsKey(mpVar)) {
                        if (j()) {
                            b();
                        }
                    } else {
                        arrayList.add((w45) cuVar.get(mpVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.O.add(mfg.a.submit(new afg(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    @Override
    public final void a0(int i) {
        g(new gt2(8, null, null));
    }

    public final void b() {
        lfg lfgVar = this.a;
        lfgVar.a.lock();
        try {
            lfgVar.o.e();
            lfgVar.m = new xeg(lfgVar);
            lfgVar.m.C0();
            lfgVar.b.signalAll();
            lfgVar.a.unlock();
            mfg.a.execute(new o6a(this, (byte) 27));
            pna pnaVar = this.w;
            if (pnaVar != null) {
                if (this.J) {
                    fm5 fm5Var = this.I;
                    z6i.h(fm5Var);
                    boolean z = this.K;
                    try {
                        mgg mggVar = (mgg) pnaVar.k();
                        Integer num = pnaVar.I;
                        z6i.h(num);
                        int intValue = num.intValue();
                        Parcel c = mggVar.c();
                        yfg.c(c, fm5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        mggVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                h(false);
            }
            for (mp mpVar : lfgVar.i.keySet()) {
                w45 w45Var = (w45) lfgVar.f.get(mpVar);
                z6i.h(w45Var);
                w45Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            lfgVar.p.p0(bundle);
        } catch (Throwable th) {
            lfgVar.a.unlock();
            throw th;
        }
    }

    public final void c(defpackage.gt2 r3, defpackage.op r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dfg.c(gt2, op, boolean):void");
    }

    @Override
    public final di0 e(di0 di0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void f() {
        this.y = false;
        lfg lfgVar = this.a;
        lfgVar.o.J = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            mp mpVar = (mp) it.next();
            HashMap hashMap = lfgVar.i;
            if (!hashMap.containsKey(mpVar)) {
                hashMap.put(mpVar, new gt2(17, null, null));
            }
        }
    }

    public final void g(gt2 gt2Var) {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        h(!gt2Var.b());
        lfg lfgVar = this.a;
        lfgVar.h();
        lfgVar.p.j(gt2Var);
    }

    public final void h(boolean z) {
        pna pnaVar = this.w;
        if (pnaVar != null) {
            if (pnaVar.q() && z) {
                try {
                    mgg mggVar = (mgg) pnaVar.k();
                    Integer num = pnaVar.I;
                    z6i.h(num);
                    int intValue = num.intValue();
                    Parcel c = mggVar.c();
                    c.writeInt(intValue);
                    mggVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            pnaVar.c();
            z6i.h(this.L);
            this.I = null;
        }
    }

    public final boolean i(int i) {
        String str;
        if (this.h != i) {
            gfg gfgVar = this.a.o;
            gfgVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(gfgVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(gfgVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(gfgVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) gfgVar.Q.b).size());
            tfg tfgVar = gfgVar.d;
            if (tfgVar != null) {
                tfgVar.c("", null, printWriter, null);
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
            g(new gt2(8, null, null));
            return false;
        }
        return true;
    }

    public final boolean j() {
        lfg lfgVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            gfg gfgVar = lfgVar.o;
            gfgVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(gfgVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(gfgVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(gfgVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) gfgVar.Q.b).size());
            tfg tfgVar = gfgVar.d;
            if (tfgVar != null) {
                tfgVar.c("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            g(new gt2(8, null, null));
            return false;
        }
        gt2 gt2Var = this.e;
        if (gt2Var != null) {
            lfgVar.n = this.f;
            g(gt2Var);
            return false;
        }
        return true;
    }

    @Override
    public final void k(Bundle bundle) {
        if (i(1)) {
            if (bundle != null) {
                this.r.putAll(bundle);
            }
            if (j()) {
                b();
            }
        }
    }

    @Override
    public final boolean o0() {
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
    public final void d() {
    }
}
