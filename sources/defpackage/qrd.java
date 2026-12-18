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
public final class qrd implements wrd {
    public boolean H;
    public au5 I;
    public boolean J;
    public boolean K;
    public final wk4 L;
    public final rt M;
    public final g36 N;
    public final yrd a;
    public final ReentrantLock b;
    public final Context c;
    public final va5 d;
    public sw2 e;
    public int f;
    public int n;
    public f2b w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList O = new ArrayList();

    public qrd(yrd yrdVar, wk4 wk4Var, rt rtVar, va5 va5Var, g36 g36Var, ReentrantLock reentrantLock, Context context) {
        this.a = yrdVar;
        this.L = wk4Var;
        this.M = rtVar;
        this.d = va5Var;
        this.N = g36Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final boolean A() {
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
    public final void B(sw2 sw2Var, bp bpVar, boolean z) {
        if (j(1)) {
            f(sw2Var, bpVar, z);
            if (k()) {
                e();
            }
        }
    }

    @Override
    public final void E() {
        yrd yrdVar = this.a;
        HashMap hashMap = yrdVar.i;
        rt rtVar = yrdVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.H = false;
        this.J = false;
        HashMap hashMap2 = new HashMap();
        rt rtVar2 = this.M;
        Iterator it = ((pt) rtVar2.keySet()).iterator();
        while (it.hasNext()) {
            bp bpVar = (bp) it.next();
            oa5 oa5Var = (oa5) rtVar.get(bpVar.b);
            mif.h(oa5Var);
            boolean booleanValue = ((Boolean) rtVar2.get(bpVar)).booleanValue();
            if (oa5Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(bpVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(oa5Var, new lrd(this, bpVar, booleanValue));
        }
        if (this.y) {
            wk4 wk4Var = this.L;
            mif.h(wk4Var);
            g36 g36Var = this.N;
            mif.h(g36Var);
            trd trdVar = yrdVar.o;
            wk4Var.h = Integer.valueOf(System.identityHashCode(trdVar));
            prd prdVar = new prd(this);
            this.w = (f2b) g36Var.a(this.c, trdVar.h, wk4Var, (h2b) wk4Var.f, prdVar, prdVar);
        }
        this.n = rtVar.c;
        this.O.add(zrd.a.submit(new nrd(this, hashMap2, (byte) 0)));
    }

    @Override
    public final fi0 b(fi0 fi0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void c() {
        if (this.n == 0) {
            if (!this.y || this.H) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                yrd yrdVar = this.a;
                rt rtVar = yrdVar.f;
                this.n = rtVar.c;
                Iterator it = ((pt) rtVar.keySet()).iterator();
                while (it.hasNext()) {
                    zo zoVar = (zo) it.next();
                    if (yrdVar.i.containsKey(zoVar)) {
                        if (k()) {
                            e();
                        }
                    } else {
                        arrayList.add((oa5) rtVar.get(zoVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.O.add(zrd.a.submit(new nrd(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    @Override
    public final void d(Bundle bundle) {
        if (j(1)) {
            if (bundle != null) {
                this.r.putAll(bundle);
            }
            if (k()) {
                e();
            }
        }
    }

    public final void e() {
        yrd yrdVar = this.a;
        yrdVar.a.lock();
        try {
            yrdVar.o.f();
            yrdVar.m = new krd(yrdVar);
            yrdVar.m.E();
            yrdVar.b.signalAll();
            yrdVar.a.unlock();
            zrd.a.execute(new x1b(this, (byte) 20));
            f2b f2bVar = this.w;
            if (f2bVar != null) {
                if (this.J) {
                    au5 au5Var = this.I;
                    mif.h(au5Var);
                    boolean z = this.K;
                    try {
                        ysd ysdVar = (ysd) f2bVar.k();
                        Integer num = f2bVar.I;
                        mif.h(num);
                        int intValue = num.intValue();
                        Parcel c = ysdVar.c();
                        lsd.c(c, au5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        ysdVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                i(false);
            }
            for (zo zoVar : yrdVar.i.keySet()) {
                oa5 oa5Var = (oa5) yrdVar.f.get(zoVar);
                mif.h(oa5Var);
                oa5Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            yrdVar.p.y(bundle);
        } catch (Throwable th) {
            yrdVar.a.unlock();
            throw th;
        }
    }

    public final void f(defpackage.sw2 r3, defpackage.bp r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qrd.f(sw2, bp, boolean):void");
    }

    public final void g() {
        this.y = false;
        yrd yrdVar = this.a;
        yrdVar.o.J = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            zo zoVar = (zo) it.next();
            HashMap hashMap = yrdVar.i;
            if (!hashMap.containsKey(zoVar)) {
                hashMap.put(zoVar, new sw2(17, null, null));
            }
        }
    }

    public final void h(sw2 sw2Var) {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        i(!sw2Var.b());
        yrd yrdVar = this.a;
        yrdVar.h();
        yrdVar.p.e(sw2Var);
    }

    public final void i(boolean z) {
        f2b f2bVar = this.w;
        if (f2bVar != null) {
            if (f2bVar.q() && z) {
                try {
                    ysd ysdVar = (ysd) f2bVar.k();
                    Integer num = f2bVar.I;
                    mif.h(num);
                    int intValue = num.intValue();
                    Parcel c = ysdVar.c();
                    c.writeInt(intValue);
                    ysdVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            f2bVar.c();
            mif.h(this.L);
            this.I = null;
        }
    }

    public final boolean j(int i) {
        String str;
        if (this.h != i) {
            trd trdVar = this.a.o;
            trdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(trdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(trdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(trdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) trdVar.Q.a).size());
            gsd gsdVar = trdVar.d;
            if (gsdVar != null) {
                gsdVar.e("", null, printWriter, null);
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
            h(new sw2(8, null, null));
            return false;
        }
        return true;
    }

    public final boolean k() {
        yrd yrdVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            trd trdVar = yrdVar.o;
            trdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(trdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(trdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(trdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) trdVar.Q.a).size());
            gsd gsdVar = trdVar.d;
            if (gsdVar != null) {
                gsdVar.e("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            h(new sw2(8, null, null));
            return false;
        }
        sw2 sw2Var = this.e;
        if (sw2Var != null) {
            yrdVar.n = this.f;
            h(sw2Var);
            return false;
        }
        return true;
    }

    @Override
    public final void q(int i) {
        h(new sw2(8, null, null));
    }

    @Override
    public final void a() {
    }
}
