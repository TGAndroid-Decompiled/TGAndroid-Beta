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
public final class dud implements jud {
    public boolean H;
    public hv5 I;
    public boolean J;
    public boolean K;
    public final am4 L;
    public final ru M;
    public final n46 N;
    public final lud a;
    public final ReentrantLock b;
    public final Context c;
    public final dc5 d;
    public vx2 e;
    public int f;
    public int n;
    public t3b w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList O = new ArrayList();

    public dud(lud ludVar, am4 am4Var, ru ruVar, dc5 dc5Var, n46 n46Var, ReentrantLock reentrantLock, Context context) {
        this.a = ludVar;
        this.L = am4Var;
        this.M = ruVar;
        this.d = dc5Var;
        this.N = n46Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final void E(int i) {
        h(new vx2(8, null, null));
    }

    @Override
    public final boolean Q() {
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
    public final void V(vx2 vx2Var, bq bqVar, boolean z) {
        if (j(1)) {
            f(vx2Var, bqVar, z);
            if (k()) {
                d();
            }
        }
    }

    @Override
    public final void X() {
        lud ludVar = this.a;
        HashMap hashMap = ludVar.i;
        ru ruVar = ludVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.H = false;
        this.J = false;
        HashMap hashMap2 = new HashMap();
        ru ruVar2 = this.M;
        Iterator it = ((pu) ruVar2.keySet()).iterator();
        while (it.hasNext()) {
            bq bqVar = (bq) it.next();
            yb5 yb5Var = (yb5) ruVar.get(bqVar.b);
            zkf.h(yb5Var);
            boolean booleanValue = ((Boolean) ruVar2.get(bqVar)).booleanValue();
            if (yb5Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(bqVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(yb5Var, new ytd(this, bqVar, booleanValue));
        }
        if (this.y) {
            am4 am4Var = this.L;
            zkf.h(am4Var);
            n46 n46Var = this.N;
            zkf.h(n46Var);
            gud gudVar = ludVar.o;
            am4Var.h = Integer.valueOf(System.identityHashCode(gudVar));
            cud cudVar = new cud(this);
            this.w = (t3b) n46Var.a(this.c, gudVar.h, am4Var, (v3b) am4Var.f, cudVar, cudVar);
        }
        this.n = ruVar.c;
        this.O.add(mud.a.submit(new aud(this, hashMap2, (byte) 0)));
    }

    public final void a() {
        if (this.n == 0) {
            if (!this.y || this.H) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                lud ludVar = this.a;
                ru ruVar = ludVar.f;
                this.n = ruVar.c;
                Iterator it = ((pu) ruVar.keySet()).iterator();
                while (it.hasNext()) {
                    zp zpVar = (zp) it.next();
                    if (ludVar.i.containsKey(zpVar)) {
                        if (k()) {
                            d();
                        }
                    } else {
                        arrayList.add((yb5) ruVar.get(zpVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.O.add(mud.a.submit(new aud(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    @Override
    public final fj0 c(fj0 fj0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void d() {
        lud ludVar = this.a;
        ludVar.a.lock();
        try {
            ludVar.o.e();
            ludVar.m = new xtd(ludVar);
            ludVar.m.X();
            ludVar.b.signalAll();
            ludVar.a.unlock();
            mud.a.execute(new l3b(this, (byte) 21));
            t3b t3bVar = this.w;
            if (t3bVar != null) {
                if (this.J) {
                    hv5 hv5Var = this.I;
                    zkf.h(hv5Var);
                    boolean z = this.K;
                    try {
                        lvd lvdVar = (lvd) t3bVar.k();
                        Integer num = t3bVar.I;
                        zkf.h(num);
                        int intValue = num.intValue();
                        Parcel c = lvdVar.c();
                        yud.c(c, hv5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        lvdVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                i(false);
            }
            for (zp zpVar : ludVar.i.keySet()) {
                yb5 yb5Var = (yb5) ludVar.f.get(zpVar);
                zkf.h(yb5Var);
                yb5Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            ludVar.p.O(bundle);
        } catch (Throwable th) {
            ludVar.a.unlock();
            throw th;
        }
    }

    @Override
    public final void e(Bundle bundle) {
        if (j(1)) {
            if (bundle != null) {
                this.r.putAll(bundle);
            }
            if (k()) {
                d();
            }
        }
    }

    public final void f(defpackage.vx2 r3, defpackage.bq r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dud.f(vx2, bq, boolean):void");
    }

    public final void g() {
        this.y = false;
        lud ludVar = this.a;
        ludVar.o.J = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            zp zpVar = (zp) it.next();
            HashMap hashMap = ludVar.i;
            if (!hashMap.containsKey(zpVar)) {
                hashMap.put(zpVar, new vx2(17, null, null));
            }
        }
    }

    public final void h(vx2 vx2Var) {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        i(!vx2Var.b());
        lud ludVar = this.a;
        ludVar.h();
        ludVar.p.f(vx2Var);
    }

    public final void i(boolean z) {
        t3b t3bVar = this.w;
        if (t3bVar != null) {
            if (t3bVar.q() && z) {
                try {
                    lvd lvdVar = (lvd) t3bVar.k();
                    Integer num = t3bVar.I;
                    zkf.h(num);
                    int intValue = num.intValue();
                    Parcel c = lvdVar.c();
                    c.writeInt(intValue);
                    lvdVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            t3bVar.c();
            zkf.h(this.L);
            this.I = null;
        }
    }

    public final boolean j(int i) {
        String str;
        if (this.h != i) {
            gud gudVar = this.a.o;
            gudVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(gudVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(gudVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(gudVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) gudVar.Q.b).size());
            tud tudVar = gudVar.d;
            if (tudVar != null) {
                tudVar.e("", null, printWriter, null);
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
            h(new vx2(8, null, null));
            return false;
        }
        return true;
    }

    public final boolean k() {
        lud ludVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            gud gudVar = ludVar.o;
            gudVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(gudVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(gudVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(gudVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) gudVar.Q.b).size());
            tud tudVar = gudVar.d;
            if (tudVar != null) {
                tudVar.e("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            h(new vx2(8, null, null));
            return false;
        }
        vx2 vx2Var = this.e;
        if (vx2Var != null) {
            ludVar.n = this.f;
            h(vx2Var);
            return false;
        }
        return true;
    }

    @Override
    public final void b() {
    }
}
