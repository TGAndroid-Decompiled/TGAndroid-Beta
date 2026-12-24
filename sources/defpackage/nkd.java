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
public final class nkd implements tkd {
    public boolean E;
    public tp5 F;
    public boolean G;
    public boolean H;
    public final eh4 I;
    public final pt J;
    public final oy5 K;
    public final vkd a;
    public final ReentrantLock b;
    public final Context c;
    public final p65 d;
    public kv2 e;
    public int f;
    public int n;
    public cwa w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList L = new ArrayList();

    public nkd(vkd vkdVar, eh4 eh4Var, pt ptVar, p65 p65Var, oy5 oy5Var, ReentrantLock reentrantLock, Context context) {
        this.a = vkdVar;
        this.I = eh4Var;
        this.J = ptVar;
        this.d = p65Var;
        this.K = oy5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override
    public final th0 b(th0 th0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void c() {
        if (this.n == 0) {
            if (!this.y || this.E) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                vkd vkdVar = this.a;
                pt ptVar = vkdVar.f;
                this.n = ptVar.c;
                Iterator it = ((nt) ptVar.keySet()).iterator();
                while (it.hasNext()) {
                    yo yoVar = (yo) it.next();
                    if (vkdVar.i.containsKey(yoVar)) {
                        if (l()) {
                            e();
                        }
                    } else {
                        arrayList.add((k65) ptVar.get(yoVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.L.add(wkd.a.submit(new kkd(this, arrayList, (byte) 1)));
                }
            }
        }
    }

    @Override
    public final void d(Bundle bundle) {
        if (k(1)) {
            if (bundle != null) {
                this.r.putAll(bundle);
            }
            if (l()) {
                e();
            }
        }
    }

    public final void e() {
        vkd vkdVar = this.a;
        vkdVar.a.lock();
        try {
            vkdVar.o.f();
            vkdVar.m = new hkd(vkdVar);
            vkdVar.m.r();
            vkdVar.b.signalAll();
            vkdVar.a.unlock();
            wkd.a.execute(new uva(this, (byte) 21));
            cwa cwaVar = this.w;
            if (cwaVar != null) {
                if (this.G) {
                    tp5 tp5Var = this.F;
                    raf.h(tp5Var);
                    boolean z = this.H;
                    try {
                        vld vldVar = (vld) cwaVar.k();
                        Integer num = cwaVar.I;
                        raf.h(num);
                        int intValue = num.intValue();
                        Parcel c = vldVar.c();
                        ild.c(c, tp5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        vldVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                j(false);
            }
            for (yo yoVar : vkdVar.i.keySet()) {
                k65 k65Var = (k65) vkdVar.f.get(yoVar);
                raf.h(k65Var);
                k65Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            vkdVar.p.o(bundle);
        } catch (Throwable th) {
            vkdVar.a.unlock();
            throw th;
        }
    }

    public final void f(defpackage.kv2 r3, defpackage.ap r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nkd.f(kv2, ap, boolean):void");
    }

    public final void g() {
        this.y = false;
        vkd vkdVar = this.a;
        vkdVar.o.G = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            yo yoVar = (yo) it.next();
            HashMap hashMap = vkdVar.i;
            if (!hashMap.containsKey(yoVar)) {
                hashMap.put(yoVar, new kv2(17, null, null));
            }
        }
    }

    public final void h(kv2 kv2Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        j(!kv2Var.b());
        vkd vkdVar = this.a;
        vkdVar.h();
        vkdVar.p.c(kv2Var);
    }

    @Override
    public final void i(int i) {
        h(new kv2(8, null, null));
    }

    public final void j(boolean z) {
        cwa cwaVar = this.w;
        if (cwaVar != null) {
            if (cwaVar.q() && z) {
                try {
                    vld vldVar = (vld) cwaVar.k();
                    Integer num = cwaVar.I;
                    raf.h(num);
                    int intValue = num.intValue();
                    Parcel c = vldVar.c();
                    c.writeInt(intValue);
                    vldVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            cwaVar.c();
            raf.h(this.I);
            this.F = null;
        }
    }

    public final boolean k(int i) {
        String str;
        if (this.h != i) {
            qkd qkdVar = this.a.o;
            qkdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(qkdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(qkdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(qkdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) qkdVar.N.b).size());
            dld dldVar = qkdVar.d;
            if (dldVar != null) {
                dldVar.e("", null, printWriter, null);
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
            h(new kv2(8, null, null));
            return false;
        }
        return true;
    }

    public final boolean l() {
        vkd vkdVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            qkd qkdVar = vkdVar.o;
            qkdVar.getClass();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(qkdVar.f);
            printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(qkdVar.r);
            printWriter.append((CharSequence) " mWorkQueue.size()=").print(qkdVar.n.size());
            printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) qkdVar.N.b).size());
            dld dldVar = qkdVar.d;
            if (dldVar != null) {
                dldVar.e("", null, printWriter, null);
            }
            Log.w("GACConnecting", stringWriter.toString());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            h(new kv2(8, null, null));
            return false;
        }
        kv2 kv2Var = this.e;
        if (kv2Var != null) {
            vkdVar.n = this.f;
            h(kv2Var);
            return false;
        }
        return true;
    }

    @Override
    public final boolean p() {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        j(true);
        this.a.h();
        return true;
    }

    @Override
    public final void q(kv2 kv2Var, ap apVar, boolean z) {
        if (k(1)) {
            f(kv2Var, apVar, z);
            if (l()) {
                e();
            }
        }
    }

    @Override
    public final void r() {
        vkd vkdVar = this.a;
        HashMap hashMap = vkdVar.i;
        pt ptVar = vkdVar.f;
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
            k65 k65Var = (k65) ptVar.get(apVar.b);
            raf.h(k65Var);
            boolean booleanValue = ((Boolean) ptVar2.get(apVar)).booleanValue();
            if (k65Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(apVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(k65Var, new ikd(this, apVar, booleanValue));
        }
        if (this.y) {
            eh4 eh4Var = this.I;
            raf.h(eh4Var);
            oy5 oy5Var = this.K;
            raf.h(oy5Var);
            qkd qkdVar = vkdVar.o;
            eh4Var.h = Integer.valueOf(System.identityHashCode(qkdVar));
            mkd mkdVar = new mkd(this);
            this.w = (cwa) oy5Var.a(this.c, qkdVar.h, eh4Var, (ewa) eh4Var.f, mkdVar, mkdVar);
        }
        this.n = ptVar.c;
        this.L.add(wkd.a.submit(new kkd(this, hashMap2, (byte) 0)));
    }

    @Override
    public final void a() {
    }
}
