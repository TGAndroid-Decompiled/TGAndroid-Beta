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
public final class scd implements ycd {
    public boolean E;
    public rm5 F;
    public boolean G;
    public boolean H;
    public final zf4 I;
    public final bt J;
    public final mv5 K;
    public final add a;
    public final ReentrantLock b;
    public final Context c;
    public final t35 d;
    public ru2 e;
    public int f;
    public int n;
    public oqa w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList L = new ArrayList();

    public scd(add addVar, zf4 zf4Var, bt btVar, t35 t35Var, mv5 mv5Var, ReentrantLock reentrantLock, Context context) {
        this.a = addVar;
        this.I = zf4Var;
        this.J = btVar;
        this.d = t35Var;
        this.K = mv5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final void F0(int i) {
        g(new ru2(8, null, null));
    }

    @Override
    public final void H1() {
        add addVar = this.a;
        HashMap hashMap = addVar.i;
        bt btVar = addVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.E = false;
        this.G = false;
        HashMap hashMap2 = new HashMap();
        bt btVar2 = this.J;
        Iterator it = ((zs) btVar2.keySet()).iterator();
        while (it.hasNext()) {
            mo moVar = (mo) it.next();
            n35 n35Var = (n35) btVar.get(moVar.b);
            v2f.h(n35Var);
            boolean booleanValue = ((Boolean) btVar2.get(moVar)).booleanValue();
            if (n35Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(moVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(n35Var, new ncd(this, moVar, booleanValue));
        }
        if (this.y) {
            zf4 zf4Var = this.I;
            v2f.h(zf4Var);
            mv5 mv5Var = this.K;
            v2f.h(mv5Var);
            vcd vcdVar = addVar.o;
            zf4Var.h = Integer.valueOf(System.identityHashCode(vcdVar));
            rcd rcdVar = new rcd(this);
            this.w = (oqa) mv5Var.a(this.c, vcdVar.h, zf4Var, (qqa) zf4Var.f, rcdVar, rcdVar);
        }
        this.n = btVar.c;
        this.L.add(bdd.a.submit(new pcd(this, hashMap2, (byte) 0)));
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
                add addVar = this.a;
                bt btVar = addVar.f;
                this.n = btVar.c;
                Iterator it = ((zs) btVar.keySet()).iterator();
                while (it.hasNext()) {
                    ko koVar = (ko) it.next();
                    if (addVar.i.containsKey(koVar)) {
                        if (j()) {
                            d();
                        }
                    } else {
                        arrayList.add((n35) btVar.get(koVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.L.add(bdd.a.submit(new pcd(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    @Override
    public final hh0 c(hh0 hh0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void d() {
        add addVar = this.a;
        addVar.a.lock();
        try {
            addVar.o.e();
            addVar.m = new mcd(addVar);
            addVar.m.H1();
            addVar.b.signalAll();
            addVar.a.unlock();
            bdd.a.execute(new ppa(this, (byte) 21));
            oqa oqaVar = this.w;
            if (oqaVar != null) {
                if (this.G) {
                    rm5 rm5Var = this.F;
                    v2f.h(rm5Var);
                    boolean z = this.H;
                    try {
                        aed aedVar = (aed) oqaVar.k();
                        Integer num = oqaVar.I;
                        v2f.h(num);
                        int intValue = num.intValue();
                        Parcel c = aedVar.c();
                        ndd.c(c, rm5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        aedVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                h(false);
            }
            for (ko koVar : addVar.i.keySet()) {
                n35 n35Var = (n35) addVar.f.get(koVar);
                v2f.h(n35Var);
                n35Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            addVar.p.g1(bundle);
        } catch (Throwable th) {
            addVar.a.unlock();
            throw th;
        }
    }

    public final void e(defpackage.ru2 r3, defpackage.mo r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.scd.e(ru2, mo, boolean):void");
    }

    public final void f() {
        this.y = false;
        add addVar = this.a;
        addVar.o.G = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            ko koVar = (ko) it.next();
            HashMap hashMap = addVar.i;
            if (!hashMap.containsKey(koVar)) {
                hashMap.put(koVar, new ru2(17, null, null));
            }
        }
    }

    public final void g(ru2 ru2Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        h(!ru2Var.b());
        add addVar = this.a;
        addVar.h();
        addVar.p.f(ru2Var);
    }

    public final void h(boolean z) {
        oqa oqaVar = this.w;
        if (oqaVar != null) {
            if (oqaVar.q() && z) {
                try {
                    aed aedVar = (aed) oqaVar.k();
                    Integer num = oqaVar.I;
                    v2f.h(num);
                    int intValue = num.intValue();
                    Parcel c = aedVar.c();
                    c.writeInt(intValue);
                    aedVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            oqaVar.c();
            v2f.h(this.I);
            this.F = null;
        }
    }

    public final boolean i(int i) {
        String str;
        if (this.h != i) {
            vcd vcdVar = this.a.o;
            vcdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(vcdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(vcdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(vcdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) vcdVar.N.b).size());
            idd iddVar = vcdVar.d;
            if (iddVar != null) {
                iddVar.e("", null, printWriter, null);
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
            g(new ru2(8, null, null));
            return false;
        }
        return true;
    }

    public final boolean j() {
        add addVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            vcd vcdVar = addVar.o;
            vcdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(vcdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(vcdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(vcdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) vcdVar.N.b).size());
            idd iddVar = vcdVar.d;
            if (iddVar != null) {
                iddVar.e("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            g(new ru2(8, null, null));
            return false;
        }
        ru2 ru2Var = this.e;
        if (ru2Var != null) {
            addVar.n = this.f;
            g(ru2Var);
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
    public final void x1(ru2 ru2Var, mo moVar, boolean z) {
        if (i(1)) {
            e(ru2Var, moVar, z);
            if (j()) {
                d();
            }
        }
    }

    @Override
    public final void a() {
    }
}
