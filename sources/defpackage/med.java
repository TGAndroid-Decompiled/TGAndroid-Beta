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
public final class med implements sed {
    public boolean E;
    public fn5 F;
    public boolean G;
    public boolean H;
    public final ng4 I;
    public final ht J;
    public final aw5 K;
    public final ued a;
    public final ReentrantLock b;
    public final Context c;
    public final i45 d;
    public wu2 e;
    public int f;
    public int n;
    public hsa w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList L = new ArrayList();

    public med(ued uedVar, ng4 ng4Var, ht htVar, i45 i45Var, aw5 aw5Var, ReentrantLock reentrantLock, Context context) {
        this.a = uedVar;
        this.I = ng4Var;
        this.J = htVar;
        this.d = i45Var;
        this.K = aw5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final void E0(int i) {
        g(new wu2(8, null, null));
    }

    @Override
    public final void G1() {
        ued uedVar = this.a;
        HashMap hashMap = uedVar.i;
        ht htVar = uedVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.E = false;
        this.G = false;
        HashMap hashMap2 = new HashMap();
        ht htVar2 = this.J;
        Iterator it = ((ft) htVar2.keySet()).iterator();
        while (it.hasNext()) {
            so soVar = (so) it.next();
            c45 c45Var = (c45) htVar.get(soVar.b);
            r4f.h(c45Var);
            boolean booleanValue = ((Boolean) htVar2.get(soVar)).booleanValue();
            if (c45Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(soVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(c45Var, new hed(this, soVar, booleanValue));
        }
        if (this.y) {
            ng4 ng4Var = this.I;
            r4f.h(ng4Var);
            aw5 aw5Var = this.K;
            r4f.h(aw5Var);
            ped pedVar = uedVar.o;
            ng4Var.h = Integer.valueOf(System.identityHashCode(pedVar));
            led ledVar = new led(this);
            this.w = (hsa) aw5Var.a(this.c, pedVar.h, ng4Var, (jsa) ng4Var.f, ledVar, ledVar);
        }
        this.n = htVar.c;
        this.L.add(ved.a.submit(new jed(this, hashMap2, (byte) 0)));
    }

    public final void b() {
        if (this.n == 0) {
            if (!this.y || this.E) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                ued uedVar = this.a;
                ht htVar = uedVar.f;
                this.n = htVar.c;
                Iterator it = ((ft) htVar.keySet()).iterator();
                while (it.hasNext()) {
                    qo qoVar = (qo) it.next();
                    if (uedVar.i.containsKey(qoVar)) {
                        if (k()) {
                            d();
                        }
                    } else {
                        arrayList.add((c45) htVar.get(qoVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.L.add(ved.a.submit(new jed(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    @Override
    public final mh0 c(mh0 mh0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void d() {
        ued uedVar = this.a;
        uedVar.a.lock();
        try {
            uedVar.o.e();
            uedVar.m = new ged(uedVar);
            uedVar.m.G1();
            uedVar.b.signalAll();
            uedVar.a.unlock();
            ved.a.execute(new jra(this, (byte) 20));
            hsa hsaVar = this.w;
            if (hsaVar != null) {
                if (this.G) {
                    fn5 fn5Var = this.F;
                    r4f.h(fn5Var);
                    boolean z = this.H;
                    try {
                        ufd ufdVar = (ufd) hsaVar.k();
                        Integer num = hsaVar.I;
                        r4f.h(num);
                        int intValue = num.intValue();
                        Parcel c = ufdVar.c();
                        hfd.c(c, fn5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        ufdVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                i(false);
            }
            for (qo qoVar : uedVar.i.keySet()) {
                c45 c45Var = (c45) uedVar.f.get(qoVar);
                r4f.h(c45Var);
                c45Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            uedVar.p.d1(bundle);
        } catch (Throwable th) {
            uedVar.a.unlock();
            throw th;
        }
    }

    public final void e(defpackage.wu2 r3, defpackage.so r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.med.e(wu2, so, boolean):void");
    }

    public final void f() {
        this.y = false;
        ued uedVar = this.a;
        uedVar.o.G = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            qo qoVar = (qo) it.next();
            HashMap hashMap = uedVar.i;
            if (!hashMap.containsKey(qoVar)) {
                hashMap.put(qoVar, new wu2(17, null, null));
            }
        }
    }

    @Override
    public final boolean f1() {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        i(true);
        this.a.h();
        return true;
    }

    public final void g(wu2 wu2Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        i(!wu2Var.b());
        ued uedVar = this.a;
        uedVar.h();
        uedVar.p.v(wu2Var);
    }

    @Override
    public final void h(Bundle bundle) {
        if (j(1)) {
            if (bundle != null) {
                this.r.putAll(bundle);
            }
            if (k()) {
                d();
            }
        }
    }

    public final void i(boolean z) {
        hsa hsaVar = this.w;
        if (hsaVar != null) {
            if (hsaVar.q() && z) {
                try {
                    ufd ufdVar = (ufd) hsaVar.k();
                    Integer num = hsaVar.I;
                    r4f.h(num);
                    int intValue = num.intValue();
                    Parcel c = ufdVar.c();
                    c.writeInt(intValue);
                    ufdVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            hsaVar.c();
            r4f.h(this.I);
            this.F = null;
        }
    }

    public final boolean j(int i) {
        String str;
        if (this.h != i) {
            ped pedVar = this.a.o;
            pedVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(pedVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(pedVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(pedVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) pedVar.N.b).size());
            cfd cfdVar = pedVar.d;
            if (cfdVar != null) {
                cfdVar.e("", null, printWriter, null);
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
        ued uedVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            ped pedVar = uedVar.o;
            pedVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(pedVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(pedVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(pedVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) pedVar.N.b).size());
            cfd cfdVar = pedVar.d;
            if (cfdVar != null) {
                cfdVar.e("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            g(new wu2(8, null, null));
            return false;
        }
        wu2 wu2Var = this.e;
        if (wu2Var != null) {
            uedVar.n = this.f;
            g(wu2Var);
            return false;
        }
        return true;
    }

    @Override
    public final void q1(wu2 wu2Var, so soVar, boolean z) {
        if (j(1)) {
            e(wu2Var, soVar, z);
            if (k()) {
                d();
            }
        }
    }

    @Override
    public final void a() {
    }
}
