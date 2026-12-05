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
public final class ged implements med {
    public boolean E;
    public zm5 F;
    public boolean G;
    public boolean H;
    public final jg4 I;
    public final ct J;
    public final vv5 K;
    public final oed a;
    public final ReentrantLock b;
    public final Context c;
    public final c45 d;
    public su2 e;
    public int f;
    public int n;
    public ura w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList L = new ArrayList();

    public ged(oed oedVar, jg4 jg4Var, ct ctVar, c45 c45Var, vv5 vv5Var, ReentrantLock reentrantLock, Context context) {
        this.a = oedVar;
        this.I = jg4Var;
        this.J = ctVar;
        this.d = c45Var;
        this.K = vv5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final void G0(int i) {
        g(new su2(8, null, null));
    }

    @Override
    public final void I1() {
        oed oedVar = this.a;
        HashMap hashMap = oedVar.i;
        ct ctVar = oedVar.f;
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
            w35 w35Var = (w35) ctVar.get(noVar.b);
            n4f.h(w35Var);
            boolean booleanValue = ((Boolean) ctVar2.get(noVar)).booleanValue();
            if (w35Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(noVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(w35Var, new bed(this, noVar, booleanValue));
        }
        if (this.y) {
            jg4 jg4Var = this.I;
            n4f.h(jg4Var);
            vv5 vv5Var = this.K;
            n4f.h(vv5Var);
            jed jedVar = oedVar.o;
            jg4Var.h = Integer.valueOf(System.identityHashCode(jedVar));
            fed fedVar = new fed(this);
            this.w = (ura) vv5Var.a(this.c, jedVar.h, jg4Var, (wra) jg4Var.f, fedVar, fedVar);
        }
        this.n = ctVar.c;
        this.L.add(ped.a.submit(new ded(this, hashMap2, (byte) 0)));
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
                oed oedVar = this.a;
                ct ctVar = oedVar.f;
                this.n = ctVar.c;
                Iterator it = ((at) ctVar.keySet()).iterator();
                while (it.hasNext()) {
                    lo loVar = (lo) it.next();
                    if (oedVar.i.containsKey(loVar)) {
                        if (j()) {
                            d();
                        }
                    } else {
                        arrayList.add((w35) ctVar.get(loVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.L.add(ped.a.submit(new ded(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    @Override
    public final ih0 c(ih0 ih0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void d() {
        oed oedVar = this.a;
        oedVar.a.lock();
        try {
            oedVar.o.e();
            oedVar.m = new aed(oedVar);
            oedVar.m.I1();
            oedVar.b.signalAll();
            oedVar.a.unlock();
            ped.a.execute(new wqa(this, (byte) 21));
            ura uraVar = this.w;
            if (uraVar != null) {
                if (this.G) {
                    zm5 zm5Var = this.F;
                    n4f.h(zm5Var);
                    boolean z = this.H;
                    try {
                        ofd ofdVar = (ofd) uraVar.k();
                        Integer num = uraVar.I;
                        n4f.h(num);
                        int intValue = num.intValue();
                        Parcel c = ofdVar.c();
                        bfd.c(c, zm5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        ofdVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                h(false);
            }
            for (lo loVar : oedVar.i.keySet()) {
                w35 w35Var = (w35) oedVar.f.get(loVar);
                n4f.h(w35Var);
                w35Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            oedVar.p.h1(bundle);
        } catch (Throwable th) {
            oedVar.a.unlock();
            throw th;
        }
    }

    public final void e(defpackage.su2 r3, defpackage.no r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ged.e(su2, no, boolean):void");
    }

    public final void f() {
        this.y = false;
        oed oedVar = this.a;
        oedVar.o.G = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            lo loVar = (lo) it.next();
            HashMap hashMap = oedVar.i;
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
        oed oedVar = this.a;
        oedVar.h();
        oedVar.p.w(su2Var);
    }

    public final void h(boolean z) {
        ura uraVar = this.w;
        if (uraVar != null) {
            if (uraVar.q() && z) {
                try {
                    ofd ofdVar = (ofd) uraVar.k();
                    Integer num = uraVar.I;
                    n4f.h(num);
                    int intValue = num.intValue();
                    Parcel c = ofdVar.c();
                    c.writeInt(intValue);
                    ofdVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            uraVar.c();
            n4f.h(this.I);
            this.F = null;
        }
    }

    public final boolean i(int i) {
        String str;
        if (this.h != i) {
            jed jedVar = this.a.o;
            jedVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(jedVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(jedVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(jedVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) jedVar.N.b).size());
            wed wedVar = jedVar.d;
            if (wedVar != null) {
                wedVar.e("", null, printWriter, null);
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
        oed oedVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            jed jedVar = oedVar.o;
            jedVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(jedVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(jedVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(jedVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) jedVar.N.b).size());
            wed wedVar = jedVar.d;
            if (wedVar != null) {
                wedVar.e("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            g(new su2(8, null, null));
            return false;
        }
        su2 su2Var = this.e;
        if (su2Var != null) {
            oedVar.n = this.f;
            g(su2Var);
            return false;
        }
        return true;
    }

    @Override
    public final boolean n1() {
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
    public final void y1(su2 su2Var, no noVar, boolean z) {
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
