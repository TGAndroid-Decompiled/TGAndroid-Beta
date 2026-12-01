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
public final class pbd implements vbd {
    public boolean E;
    public wl5 F;
    public boolean G;
    public boolean H;
    public final df4 I;
    public final os J;
    public final ru5 K;
    public final xbd a;
    public final ReentrantLock b;
    public final Context c;
    public final y25 d;
    public zt2 e;
    public int f;
    public int n;
    public upa w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList L = new ArrayList();

    public pbd(xbd xbdVar, df4 df4Var, os osVar, y25 y25Var, ru5 ru5Var, ReentrantLock reentrantLock, Context context) {
        this.a = xbdVar;
        this.I = df4Var;
        this.J = osVar;
        this.d = y25Var;
        this.K = ru5Var;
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
        xbd xbdVar = this.a;
        HashMap hashMap = xbdVar.i;
        os osVar = xbdVar.f;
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
            s25 s25Var = (s25) osVar.get(ynVar.b);
            t1f.h(s25Var);
            boolean booleanValue = ((Boolean) osVar2.get(ynVar)).booleanValue();
            if (s25Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(ynVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(s25Var, new kbd(this, ynVar, booleanValue));
        }
        if (this.y) {
            df4 df4Var = this.I;
            t1f.h(df4Var);
            ru5 ru5Var = this.K;
            t1f.h(ru5Var);
            sbd sbdVar = xbdVar.o;
            df4Var.h = Integer.valueOf(System.identityHashCode(sbdVar));
            obd obdVar = new obd(this);
            this.w = (upa) ru5Var.a(this.c, sbdVar.h, df4Var, (wpa) df4Var.f, obdVar, obdVar);
        }
        this.n = osVar.c;
        this.L.add(ybd.a.submit(new mbd(this, hashMap2, (byte) 0)));
    }

    public final void b() {
        if (this.n == 0) {
            if (!this.y || this.E) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                xbd xbdVar = this.a;
                os osVar = xbdVar.f;
                this.n = osVar.c;
                Iterator it = ((ms) osVar.keySet()).iterator();
                while (it.hasNext()) {
                    wn wnVar = (wn) it.next();
                    if (xbdVar.i.containsKey(wnVar)) {
                        if (j()) {
                            d();
                        }
                    } else {
                        arrayList.add((s25) osVar.get(wnVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.L.add(ybd.a.submit(new mbd(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    @Override
    public final ug0 c(ug0 ug0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void d() {
        xbd xbdVar = this.a;
        xbdVar.a.lock();
        try {
            xbdVar.o.e();
            xbdVar.m = new jbd(xbdVar);
            xbdVar.m.K1();
            xbdVar.b.signalAll();
            xbdVar.a.unlock();
            ybd.a.execute(new woa(this, (byte) 21));
            upa upaVar = this.w;
            if (upaVar != null) {
                if (this.G) {
                    wl5 wl5Var = this.F;
                    t1f.h(wl5Var);
                    boolean z = this.H;
                    try {
                        xcd xcdVar = (xcd) upaVar.k();
                        Integer num = upaVar.I;
                        t1f.h(num);
                        int intValue = num.intValue();
                        Parcel c = xcdVar.c();
                        kcd.c(c, wl5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        xcdVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                h(false);
            }
            for (wn wnVar : xbdVar.i.keySet()) {
                s25 s25Var = (s25) xbdVar.f.get(wnVar);
                t1f.h(s25Var);
                s25Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            xbdVar.p.j1(bundle);
        } catch (Throwable th) {
            xbdVar.a.unlock();
            throw th;
        }
    }

    public final void e(defpackage.zt2 r3, defpackage.yn r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pbd.e(zt2, yn, boolean):void");
    }

    public final void f() {
        this.y = false;
        xbd xbdVar = this.a;
        xbdVar.o.G = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            wn wnVar = (wn) it.next();
            HashMap hashMap = xbdVar.i;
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
        xbd xbdVar = this.a;
        xbdVar.h();
        xbdVar.p.v(zt2Var);
    }

    public final void h(boolean z) {
        upa upaVar = this.w;
        if (upaVar != null) {
            if (upaVar.q() && z) {
                try {
                    xcd xcdVar = (xcd) upaVar.k();
                    Integer num = upaVar.I;
                    t1f.h(num);
                    int intValue = num.intValue();
                    Parcel c = xcdVar.c();
                    c.writeInt(intValue);
                    xcdVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            upaVar.c();
            t1f.h(this.I);
            this.F = null;
        }
    }

    public final boolean i(int i) {
        String str;
        if (this.h != i) {
            sbd sbdVar = this.a.o;
            sbdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(sbdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(sbdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(sbdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) sbdVar.N.b).size());
            fcd fcdVar = sbdVar.d;
            if (fcdVar != null) {
                fcdVar.e("", null, printWriter, null);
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
        xbd xbdVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            sbd sbdVar = xbdVar.o;
            sbdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(sbdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(sbdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(sbdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) sbdVar.N.b).size());
            fcd fcdVar = sbdVar.d;
            if (fcdVar != null) {
                fcdVar.e("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            g(new zt2(8, null, null));
            return false;
        }
        zt2 zt2Var = this.e;
        if (zt2Var != null) {
            xbdVar.n = this.f;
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
