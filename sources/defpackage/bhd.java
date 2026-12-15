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
public final class bhd implements hhd {
    public boolean E;
    public gp5 F;
    public boolean G;
    public boolean H;
    public final hh4 I;
    public final pt J;
    public final by5 K;
    public final jhd a;
    public final ReentrantLock b;
    public final Context c;
    public final f65 d;
    public mv2 e;
    public int f;
    public int n;
    public jua w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList L = new ArrayList();

    public bhd(jhd jhdVar, hh4 hh4Var, pt ptVar, f65 f65Var, by5 by5Var, ReentrantLock reentrantLock, Context context) {
        this.a = jhdVar;
        this.I = hh4Var;
        this.J = ptVar;
        this.d = f65Var;
        this.K = by5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final void J0(int i) {
        f(new mv2(8, null, null));
    }

    @Override
    public final void O(Bundle bundle) {
        if (i(1)) {
            if (bundle != null) {
                this.r.putAll(bundle);
            }
            if (j()) {
                c();
            }
        }
    }

    public final void b() {
        if (this.n == 0) {
            if (!this.y || this.E) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                jhd jhdVar = this.a;
                pt ptVar = jhdVar.f;
                this.n = ptVar.c;
                Iterator it = ((nt) ptVar.keySet()).iterator();
                while (it.hasNext()) {
                    yo yoVar = (yo) it.next();
                    if (jhdVar.i.containsKey(yoVar)) {
                        if (j()) {
                            c();
                        }
                    } else {
                        arrayList.add((z55) ptVar.get(yoVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.L.add(khd.a.submit(new ygd(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    public final void c() {
        jhd jhdVar = this.a;
        jhdVar.a.lock();
        try {
            jhdVar.o.h();
            jhdVar.m = new vgd(jhdVar);
            jhdVar.m.x1();
            jhdVar.b.signalAll();
            jhdVar.a.unlock();
            khd.a.execute(new bua(this, (byte) 20));
            jua juaVar = this.w;
            if (juaVar != null) {
                if (this.G) {
                    gp5 gp5Var = this.F;
                    l7f.h(gp5Var);
                    boolean z = this.H;
                    try {
                        jid jidVar = (jid) juaVar.k();
                        Integer num = juaVar.I;
                        l7f.h(num);
                        int intValue = num.intValue();
                        Parcel c = jidVar.c();
                        whd.c(c, gp5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        jidVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                h(false);
            }
            for (yo yoVar : jhdVar.i.keySet()) {
                z55 z55Var = (z55) jhdVar.f.get(yoVar);
                l7f.h(z55Var);
                z55Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            jhdVar.p.d(bundle);
        } catch (Throwable th) {
            jhdVar.a.unlock();
            throw th;
        }
    }

    @Override
    public final boolean c1() {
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

    public final void d(defpackage.mv2 r3, defpackage.ap r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bhd.d(mv2, ap, boolean):void");
    }

    public final void e() {
        this.y = false;
        jhd jhdVar = this.a;
        jhdVar.o.G = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            yo yoVar = (yo) it.next();
            HashMap hashMap = jhdVar.i;
            if (!hashMap.containsKey(yoVar)) {
                hashMap.put(yoVar, new mv2(17, null, null));
            }
        }
    }

    public final void f(mv2 mv2Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        h(!mv2Var.b());
        jhd jhdVar = this.a;
        jhdVar.h();
        jhdVar.p.a(mv2Var);
    }

    @Override
    public final th0 g(th0 th0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void h(boolean z) {
        jua juaVar = this.w;
        if (juaVar != null) {
            if (juaVar.q() && z) {
                try {
                    jid jidVar = (jid) juaVar.k();
                    Integer num = juaVar.I;
                    l7f.h(num);
                    int intValue = num.intValue();
                    Parcel c = jidVar.c();
                    c.writeInt(intValue);
                    jidVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            juaVar.c();
            l7f.h(this.I);
            this.F = null;
        }
    }

    @Override
    public final void h1(mv2 mv2Var, ap apVar, boolean z) {
        if (i(1)) {
            d(mv2Var, apVar, z);
            if (j()) {
                c();
            }
        }
    }

    public final boolean i(int i) {
        String str;
        if (this.h != i) {
            ehd ehdVar = this.a.o;
            ehdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(ehdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(ehdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(ehdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) ehdVar.N.b).size());
            rhd rhdVar = ehdVar.d;
            if (rhdVar != null) {
                rhdVar.d("", null, printWriter, null);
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
            f(new mv2(8, null, null));
            return false;
        }
        return true;
    }

    public final boolean j() {
        jhd jhdVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            ehd ehdVar = jhdVar.o;
            ehdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(ehdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(ehdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(ehdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) ehdVar.N.b).size());
            rhd rhdVar = ehdVar.d;
            if (rhdVar != null) {
                rhdVar.d("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            f(new mv2(8, null, null));
            return false;
        }
        mv2 mv2Var = this.e;
        if (mv2Var != null) {
            jhdVar.n = this.f;
            f(mv2Var);
            return false;
        }
        return true;
    }

    @Override
    public final void x1() {
        jhd jhdVar = this.a;
        HashMap hashMap = jhdVar.i;
        pt ptVar = jhdVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.E = false;
        this.G = false;
        HashMap hashMap2 = new HashMap();
        pt ptVar2 = this.J;
        Iterator it = ((nt) ptVar2.keySet()).iterator();
        while (it.hasNext()) {
            ap apVar = (ap) it.next();
            z55 z55Var = (z55) ptVar.get(apVar.b);
            l7f.h(z55Var);
            boolean booleanValue = ((Boolean) ptVar2.get(apVar)).booleanValue();
            if (z55Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(apVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(z55Var, new wgd(this, apVar, booleanValue));
        }
        if (this.y) {
            hh4 hh4Var = this.I;
            l7f.h(hh4Var);
            by5 by5Var = this.K;
            l7f.h(by5Var);
            ehd ehdVar = jhdVar.o;
            hh4Var.h = Integer.valueOf(System.identityHashCode(ehdVar));
            ahd ahdVar = new ahd(this);
            this.w = (jua) by5Var.a(this.c, ehdVar.h, hh4Var, (lua) hh4Var.f, ahdVar, ahdVar);
        }
        this.n = ptVar.c;
        this.L.add(khd.a.submit(new ygd(this, hashMap2, (byte) 0)));
    }

    @Override
    public final void a() {
    }
}
