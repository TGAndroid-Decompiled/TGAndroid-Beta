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
public final class sbd implements ybd {
    public boolean E;
    public xl5 F;
    public boolean G;
    public boolean H;
    public final ef4 I;
    public final os J;
    public final su5 K;
    public final acd a;
    public final ReentrantLock b;
    public final Context c;
    public final z25 d;
    public zt2 e;
    public int f;
    public int n;
    public xpa w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList L = new ArrayList();

    public sbd(acd acdVar, ef4 ef4Var, os osVar, z25 z25Var, su5 su5Var, ReentrantLock reentrantLock, Context context) {
        this.a = acdVar;
        this.I = ef4Var;
        this.J = osVar;
        this.d = z25Var;
        this.K = su5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final void A1(zt2 zt2Var, yn ynVar, boolean z) {
        if (i(1)) {
            e(zt2Var, ynVar, z);
            if (j()) {
                d();
            }
        }
    }

    @Override
    public final void I0(int i) {
        g(new zt2(8, null, null));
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

    @Override
    public final void K1() {
        acd acdVar = this.a;
        HashMap hashMap = acdVar.i;
        os osVar = acdVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.E = false;
        this.G = false;
        HashMap hashMap2 = new HashMap();
        os osVar2 = this.J;
        Iterator it = ((ms) osVar2.keySet()).iterator();
        while (it.hasNext()) {
            yn ynVar = (yn) it.next();
            t25 t25Var = (t25) osVar.get(ynVar.b);
            w1f.h(t25Var);
            boolean booleanValue = ((Boolean) osVar2.get(ynVar)).booleanValue();
            if (t25Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(ynVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(t25Var, new nbd(this, ynVar, booleanValue));
        }
        if (this.y) {
            ef4 ef4Var = this.I;
            w1f.h(ef4Var);
            su5 su5Var = this.K;
            w1f.h(su5Var);
            vbd vbdVar = acdVar.o;
            ef4Var.h = Integer.valueOf(System.identityHashCode(vbdVar));
            rbd rbdVar = new rbd(this);
            this.w = (xpa) su5Var.a(this.c, vbdVar.h, ef4Var, (zpa) ef4Var.f, rbdVar, rbdVar);
        }
        this.n = osVar.c;
        this.L.add(bcd.a.submit(new pbd(this, hashMap2, (byte) 0)));
    }

    public final void b() {
        if (this.n == 0) {
            if (!this.y || this.E) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                acd acdVar = this.a;
                os osVar = acdVar.f;
                this.n = osVar.c;
                Iterator it = ((ms) osVar.keySet()).iterator();
                while (it.hasNext()) {
                    wn wnVar = (wn) it.next();
                    if (acdVar.i.containsKey(wnVar)) {
                        if (j()) {
                            d();
                        }
                    } else {
                        arrayList.add((t25) osVar.get(wnVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.L.add(bcd.a.submit(new pbd(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    @Override
    public final ug0 c(ug0 ug0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void d() {
        acd acdVar = this.a;
        acdVar.a.lock();
        try {
            acdVar.o.e();
            acdVar.m = new mbd(acdVar);
            acdVar.m.K1();
            acdVar.b.signalAll();
            acdVar.a.unlock();
            bcd.a.execute(new zoa(this, (byte) 21));
            xpa xpaVar = this.w;
            if (xpaVar != null) {
                if (this.G) {
                    xl5 xl5Var = this.F;
                    w1f.h(xl5Var);
                    boolean z = this.H;
                    try {
                        add addVar = (add) xpaVar.k();
                        Integer num = xpaVar.I;
                        w1f.h(num);
                        int intValue = num.intValue();
                        Parcel c = addVar.c();
                        ncd.c(c, xl5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        addVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                h(false);
            }
            for (wn wnVar : acdVar.i.keySet()) {
                t25 t25Var = (t25) acdVar.f.get(wnVar);
                w1f.h(t25Var);
                t25Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            acdVar.p.j1(bundle);
        } catch (Throwable th) {
            acdVar.a.unlock();
            throw th;
        }
    }

    public final void e(defpackage.zt2 r3, defpackage.yn r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sbd.e(zt2, yn, boolean):void");
    }

    public final void f() {
        this.y = false;
        acd acdVar = this.a;
        acdVar.o.G = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            wn wnVar = (wn) it.next();
            HashMap hashMap = acdVar.i;
            if (!hashMap.containsKey(wnVar)) {
                hashMap.put(wnVar, new zt2(17, null, null));
            }
        }
    }

    public final void g(zt2 zt2Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        h(!zt2Var.b());
        acd acdVar = this.a;
        acdVar.h();
        acdVar.p.v(zt2Var);
    }

    public final void h(boolean z) {
        xpa xpaVar = this.w;
        if (xpaVar != null) {
            if (xpaVar.q() && z) {
                try {
                    add addVar = (add) xpaVar.k();
                    Integer num = xpaVar.I;
                    w1f.h(num);
                    int intValue = num.intValue();
                    Parcel c = addVar.c();
                    c.writeInt(intValue);
                    addVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            xpaVar.c();
            w1f.h(this.I);
            this.F = null;
        }
    }

    public final boolean i(int i) {
        String str;
        if (this.h != i) {
            vbd vbdVar = this.a.o;
            vbdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(vbdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(vbdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(vbdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) vbdVar.N.b).size());
            icd icdVar = vbdVar.d;
            if (icdVar != null) {
                icdVar.e("", null, printWriter, null);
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
            g(new zt2(8, null, null));
            return false;
        }
        return true;
    }

    public final boolean j() {
        acd acdVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            vbd vbdVar = acdVar.o;
            vbdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(vbdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(vbdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(vbdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) vbdVar.N.b).size());
            icd icdVar = vbdVar.d;
            if (icdVar != null) {
                icdVar.e("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            g(new zt2(8, null, null));
            return false;
        }
        zt2 zt2Var = this.e;
        if (zt2Var != null) {
            acdVar.n = this.f;
            g(zt2Var);
            return false;
        }
        return true;
    }

    @Override
    public final boolean p1() {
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
    public final void a() {
    }
}
