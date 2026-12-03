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
public final class rcd implements xcd {
    public boolean E;
    public qm5 F;
    public boolean G;
    public boolean H;
    public final yf4 I;
    public final bt J;
    public final lv5 K;
    public final zcd a;
    public final ReentrantLock b;
    public final Context c;
    public final s35 d;
    public ru2 e;
    public int f;
    public int n;
    public nqa w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList L = new ArrayList();

    public rcd(zcd zcdVar, yf4 yf4Var, bt btVar, s35 s35Var, lv5 lv5Var, ReentrantLock reentrantLock, Context context) {
        this.a = zcdVar;
        this.I = yf4Var;
        this.J = btVar;
        this.d = s35Var;
        this.K = lv5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final void F0(int i) {
        g(new ru2(8, null, null));
    }

    @Override
    public final void H1() {
        zcd zcdVar = this.a;
        HashMap hashMap = zcdVar.i;
        bt btVar = zcdVar.f;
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
            m35 m35Var = (m35) btVar.get(moVar.b);
            u2f.h(m35Var);
            boolean booleanValue = ((Boolean) btVar2.get(moVar)).booleanValue();
            if (m35Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(moVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(m35Var, new mcd(this, moVar, booleanValue));
        }
        if (this.y) {
            yf4 yf4Var = this.I;
            u2f.h(yf4Var);
            lv5 lv5Var = this.K;
            u2f.h(lv5Var);
            ucd ucdVar = zcdVar.o;
            yf4Var.h = Integer.valueOf(System.identityHashCode(ucdVar));
            qcd qcdVar = new qcd(this);
            this.w = (nqa) lv5Var.a(this.c, ucdVar.h, yf4Var, (pqa) yf4Var.f, qcdVar, qcdVar);
        }
        this.n = btVar.c;
        this.L.add(add.a.submit(new ocd(this, hashMap2, (byte) 0)));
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
                zcd zcdVar = this.a;
                bt btVar = zcdVar.f;
                this.n = btVar.c;
                Iterator it = ((zs) btVar.keySet()).iterator();
                while (it.hasNext()) {
                    ko koVar = (ko) it.next();
                    if (zcdVar.i.containsKey(koVar)) {
                        if (j()) {
                            d();
                        }
                    } else {
                        arrayList.add((m35) btVar.get(koVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.L.add(add.a.submit(new ocd(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    @Override
    public final hh0 c(hh0 hh0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void d() {
        zcd zcdVar = this.a;
        zcdVar.a.lock();
        try {
            zcdVar.o.e();
            zcdVar.m = new lcd(zcdVar);
            zcdVar.m.H1();
            zcdVar.b.signalAll();
            zcdVar.a.unlock();
            add.a.execute(new opa(this, (byte) 21));
            nqa nqaVar = this.w;
            if (nqaVar != null) {
                if (this.G) {
                    qm5 qm5Var = this.F;
                    u2f.h(qm5Var);
                    boolean z = this.H;
                    try {
                        zdd zddVar = (zdd) nqaVar.k();
                        Integer num = nqaVar.I;
                        u2f.h(num);
                        int intValue = num.intValue();
                        Parcel c = zddVar.c();
                        mdd.c(c, qm5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        zddVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                h(false);
            }
            for (ko koVar : zcdVar.i.keySet()) {
                m35 m35Var = (m35) zcdVar.f.get(koVar);
                u2f.h(m35Var);
                m35Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            zcdVar.p.g1(bundle);
        } catch (Throwable th) {
            zcdVar.a.unlock();
            throw th;
        }
    }

    public final void e(defpackage.ru2 r3, defpackage.mo r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rcd.e(ru2, mo, boolean):void");
    }

    public final void f() {
        this.y = false;
        zcd zcdVar = this.a;
        zcdVar.o.G = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            ko koVar = (ko) it.next();
            HashMap hashMap = zcdVar.i;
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
        zcd zcdVar = this.a;
        zcdVar.h();
        zcdVar.p.f(ru2Var);
    }

    public final void h(boolean z) {
        nqa nqaVar = this.w;
        if (nqaVar != null) {
            if (nqaVar.q() && z) {
                try {
                    zdd zddVar = (zdd) nqaVar.k();
                    Integer num = nqaVar.I;
                    u2f.h(num);
                    int intValue = num.intValue();
                    Parcel c = zddVar.c();
                    c.writeInt(intValue);
                    zddVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            nqaVar.c();
            u2f.h(this.I);
            this.F = null;
        }
    }

    public final boolean i(int i) {
        String str;
        if (this.h != i) {
            ucd ucdVar = this.a.o;
            ucdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(ucdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(ucdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(ucdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) ucdVar.N.b).size());
            hdd hddVar = ucdVar.d;
            if (hddVar != null) {
                hddVar.e("", null, printWriter, null);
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
        zcd zcdVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            ucd ucdVar = zcdVar.o;
            ucdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(ucdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(ucdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(ucdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) ucdVar.N.b).size());
            hdd hddVar = ucdVar.d;
            if (hddVar != null) {
                hddVar.e("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            g(new ru2(8, null, null));
            return false;
        }
        ru2 ru2Var = this.e;
        if (ru2Var != null) {
            zcdVar.n = this.f;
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
