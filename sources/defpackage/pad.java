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
public final class pad implements vad {
    public boolean E;
    public zk5 F;
    public boolean G;
    public boolean H;
    public final ie4 I;
    public final ps J;
    public final ut5 K;
    public final xad a;
    public final ReentrantLock b;
    public final Context c;
    public final a25 d;
    public gt2 e;
    public int f;
    public int n;
    public qoa w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList L = new ArrayList();

    public pad(xad xadVar, ie4 ie4Var, ps psVar, a25 a25Var, ut5 ut5Var, ReentrantLock reentrantLock, Context context) {
        this.a = xadVar;
        this.I = ie4Var;
        this.J = psVar;
        this.d = a25Var;
        this.K = ut5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final void F0(int i) {
        g(new gt2(8, null, null));
    }

    @Override
    public final void H1() {
        xad xadVar = this.a;
        HashMap hashMap = xadVar.i;
        ps psVar = xadVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.E = false;
        this.G = false;
        HashMap hashMap2 = new HashMap();
        ps psVar2 = this.J;
        Iterator it = ((ns) psVar2.keySet()).iterator();
        while (it.hasNext()) {
            zn znVar = (zn) it.next();
            v15 v15Var = (v15) psVar.get(znVar.b);
            r0f.h(v15Var);
            boolean booleanValue = ((Boolean) psVar2.get(znVar)).booleanValue();
            if (v15Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(znVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(v15Var, new kad(this, znVar, booleanValue));
        }
        if (this.y) {
            ie4 ie4Var = this.I;
            r0f.h(ie4Var);
            ut5 ut5Var = this.K;
            r0f.h(ut5Var);
            sad sadVar = xadVar.o;
            ie4Var.h = Integer.valueOf(System.identityHashCode(sadVar));
            oad oadVar = new oad(this);
            this.w = (qoa) ut5Var.a(this.c, sadVar.h, ie4Var, (soa) ie4Var.f, oadVar, oadVar);
        }
        this.n = psVar.c;
        this.L.add(yad.a.submit(new mad(this, hashMap2, (byte) 0)));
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
                xad xadVar = this.a;
                ps psVar = xadVar.f;
                this.n = psVar.c;
                Iterator it = ((ns) psVar.keySet()).iterator();
                while (it.hasNext()) {
                    xn xnVar = (xn) it.next();
                    if (xadVar.i.containsKey(xnVar)) {
                        if (j()) {
                            d();
                        }
                    } else {
                        arrayList.add((v15) psVar.get(xnVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.L.add(yad.a.submit(new mad(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    @Override
    public final jg0 c(jg0 jg0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void d() {
        xad xadVar = this.a;
        xadVar.a.lock();
        try {
            xadVar.o.e();
            xadVar.m = new jad(xadVar);
            xadVar.m.H1();
            xadVar.b.signalAll();
            xadVar.a.unlock();
            yad.a.execute(new mqa(this, (byte) 19));
            qoa qoaVar = this.w;
            if (qoaVar != null) {
                if (this.G) {
                    zk5 zk5Var = this.F;
                    r0f.h(zk5Var);
                    boolean z = this.H;
                    try {
                        xbd xbdVar = (xbd) qoaVar.k();
                        Integer num = qoaVar.I;
                        r0f.h(num);
                        int intValue = num.intValue();
                        Parcel c = xbdVar.c();
                        kbd.c(c, zk5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        xbdVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                h(false);
            }
            for (xn xnVar : xadVar.i.keySet()) {
                v15 v15Var = (v15) xadVar.f.get(xnVar);
                r0f.h(v15Var);
                v15Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            xadVar.p.g1(bundle);
        } catch (Throwable th) {
            xadVar.a.unlock();
            throw th;
        }
    }

    public final void e(defpackage.gt2 r3, defpackage.zn r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pad.e(gt2, zn, boolean):void");
    }

    public final void f() {
        this.y = false;
        xad xadVar = this.a;
        xadVar.o.G = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            xn xnVar = (xn) it.next();
            HashMap hashMap = xadVar.i;
            if (!hashMap.containsKey(xnVar)) {
                hashMap.put(xnVar, new gt2(17, null, null));
            }
        }
    }

    public final void g(gt2 gt2Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        h(!gt2Var.b());
        xad xadVar = this.a;
        xadVar.h();
        xadVar.p.v(gt2Var);
    }

    public final void h(boolean z) {
        qoa qoaVar = this.w;
        if (qoaVar != null) {
            if (qoaVar.q() && z) {
                try {
                    xbd xbdVar = (xbd) qoaVar.k();
                    Integer num = qoaVar.I;
                    r0f.h(num);
                    int intValue = num.intValue();
                    Parcel c = xbdVar.c();
                    c.writeInt(intValue);
                    xbdVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            qoaVar.c();
            r0f.h(this.I);
            this.F = null;
        }
    }

    public final boolean i(int i) {
        String str;
        if (this.h != i) {
            sad sadVar = this.a.o;
            sadVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(sadVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(sadVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(sadVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) sadVar.N.b).size());
            fbd fbdVar = sadVar.d;
            if (fbdVar != null) {
                fbdVar.e("", null, printWriter, null);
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
        xad xadVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            sad sadVar = xadVar.o;
            sadVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(sadVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(sadVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(sadVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) sadVar.N.b).size());
            fbd fbdVar = sadVar.d;
            if (fbdVar != null) {
                fbdVar.e("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            g(new gt2(8, null, null));
            return false;
        }
        gt2 gt2Var = this.e;
        if (gt2Var != null) {
            xadVar.n = this.f;
            g(gt2Var);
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
    public final void x1(gt2 gt2Var, zn znVar, boolean z) {
        if (i(1)) {
            e(gt2Var, znVar, z);
            if (j()) {
                d();
            }
        }
    }

    @Override
    public final void a() {
    }
}
