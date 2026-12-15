package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
public final class cjd implements qhd, si9, bpd, qe6, OnCompleteListener, ija {
    public final byte a;
    public final Object b;

    public cjd(qe4 qe4Var, String[] strArr) {
        this.a = (byte) 7;
        this.b = strArr;
    }

    @Override
    public final void C(defpackage.bia r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cjd.C(bia, java.lang.String):void");
    }

    @Override
    public final void D(bia biaVar, String str) {
        w7f.j.b("onSessionStarted with sessionId = %s", str);
        w7f w7fVar = (w7f) this.b;
        w7fVar.h = (af1) biaVar;
        w7fVar.c();
        fcf fcfVar = w7fVar.g;
        fcfVar.f = str;
        w7fVar.a.a((rjf) w7fVar.c.b(fcfVar).a(), 222);
        w7f.b(w7fVar);
        w7fVar.e();
    }

    @Override
    public final void a(mv2 mv2Var) {
        ejd ejdVar = (ejd) this.b;
        ReentrantLock reentrantLock = ejdVar.o;
        reentrantLock.lock();
        try {
            ejdVar.l = mv2Var;
            ejdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 2:
                ma8 ma8Var = (ma8) obj3;
                pld pldVar = (pld) obj;
                Bundle B = pldVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                gld gldVar = new gld((TaskCompletionSource) obj2, (byte) 0);
                try {
                    osf osfVar = (osf) pldVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = twd.a;
                    obtain.writeInt(1);
                    ma8Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(gldVar);
                    osfVar.a.transact(19, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    gldVar.R(Status.h, null);
                    return;
                }
            case 3:
            case 5:
            case 6:
            default:
                cy5 cy5Var = new cy5((TaskCompletionSource) obj2, (byte) 1);
                ip ipVar = new ip(new ns2(-1, -1, 0, true), false);
                ipVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = jwd.a;
                obtain2.writeStrongBinder(cy5Var);
                jwd.b(obtain2, (GetCredentialRequest) obj3);
                jwd.b(obtain2, ipVar);
                ((up5) ((wp5) ((ms5) obj).k())).a(obtain2, 1);
                return;
            case 4:
                rif rifVar = (rif) ((k3e) obj).k();
                b0e b0eVar = new b0e((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = rifVar.R();
                int i3 = kwd.a;
                R.writeInt(1);
                ((hk6) obj3).writeToParcel(R, 0);
                kwd.c(R, b0eVar);
                R.writeString(null);
                rifVar.V(R, 63);
                return;
            case 7:
                u7f u7fVar = new u7f((TaskCompletionSource) obj2, (byte) 0);
                ind indVar = (ind) ((wkf) obj).k();
                Parcel R2 = indVar.R();
                cwd.d(R2, u7fVar);
                R2.writeStringArray((String[]) obj3);
                indVar.W(R2, 5);
                return;
            case 8:
                k2f k2fVar = new k2f((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = rwd.a;
                obtain3.writeStrongBinder(k2fVar);
                obtain3.writeInt(1);
                ((zv5) obj3).writeToParcel(obtain3, 0);
                ((iee) ((rff) obj).k()).a(obtain3, 1);
                return;
        }
    }

    @Override
    public final void b(Object obj) {
        pe6 pe6Var;
        n65 n65Var = (n65) obj;
        oy oyVar = ((y1e) this.b).b;
        synchronized (oyVar) {
            oyVar.b = false;
            pe6Var = ((re6) oyVar.c).b;
        }
        if (pe6Var != null) {
            ((qe4) oyVar.d).c(pe6Var, 2441);
        }
    }

    @Override
    public final void c(int i) {
        mv2 mv2Var;
        ejd ejdVar = (ejd) this.b;
        ReentrantLock reentrantLock = ejdVar.o;
        reentrantLock.lock();
        try {
            if (!ejdVar.n && (mv2Var = ejdVar.m) != null && mv2Var.c()) {
                ejdVar.n = true;
                ejdVar.e.onConnectionSuspended(i);
            } else {
                ejdVar.n = false;
                ejdVar.b.c(i);
                ejdVar.m = null;
                ejdVar.l = null;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void d(Bundle bundle) {
        ejd ejdVar = (ejd) this.b;
        ReentrantLock reentrantLock = ejdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = ejdVar.k;
            if (bundle2 == null) {
                ejdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            ejdVar.l = mv2.f;
            ejdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void f(bia biaVar, int i) {
        w7f w7fVar = (w7f) this.b;
        w7fVar.h = (af1) biaVar;
        w7f.a(w7fVar, i);
    }

    @Override
    public final void g(java.lang.String r13, long r14, int r16, defpackage.mod r17, long r18, long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cjd.g(java.lang.String, long, int, mod, long, long):void");
    }

    @Override
    public final void i(String str, long j, long j2, long j3) {
        itd itdVar = (itd) this.b;
        try {
            itdVar.a(new rsd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            cl6 cl6Var = vi9.k;
            Log.e(cl6Var.a, cl6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = itdVar.q.i.iterator();
        while (it.hasNext()) {
            ((ui9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override
    public final void j(bia biaVar) {
        cl6 cl6Var = w7f.j;
        cl6Var.b("onSessionStarting", new Object[0]);
        w7f w7fVar = (w7f) this.b;
        w7fVar.h = (af1) biaVar;
        if (w7fVar.g != null) {
            Log.w(cl6Var.a, cl6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        w7fVar.d();
        wff wffVar = w7fVar.c;
        fcf fcfVar = w7fVar.g;
        pjf b = wffVar.b(fcfVar);
        if (fcfVar.j == 1) {
            djf m = ejf.m(b.d());
            m.c();
            ejf.r((ejf) m.b, 17);
            b.e((ejf) m.a());
        }
        w7fVar.a.a((rjf) b.a(), 221);
    }

    @Override
    public final void l(bia biaVar, int i) {
        w7f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        w7f w7fVar = (w7f) this.b;
        w7fVar.h = (af1) biaVar;
        w7fVar.c();
        l7f.h(w7fVar.g);
        w7fVar.a.a(w7fVar.c.a(w7fVar.g, i), 225);
        w7f.b(w7fVar);
        w7fVar.e.removeCallbacks(w7fVar.d);
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                ((CountDownLatch) obj).countDown();
                return;
            default:
                af1.h((af1) ((mld) obj).c, "joinApplication", task);
                return;
        }
    }

    @Override
    public final void r(bia biaVar) {
        ((w7f) this.b).h = (af1) biaVar;
    }

    @Override
    public final void u(bia biaVar, boolean z) {
        w7f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        w7f w7fVar = (w7f) this.b;
        w7fVar.h = (af1) biaVar;
        w7fVar.c();
        l7f.h(w7fVar.g);
        pjf b = w7fVar.c.b(w7fVar.g);
        djf m = ejf.m(b.d());
        m.c();
        ejf.p((ejf) m.b, z);
        b.c();
        rjf.p((rjf) b.b, (ejf) m.a());
        w7fVar.a.a((rjf) b.a(), 227);
        w7f.b(w7fVar);
        w7fVar.e();
    }

    @Override
    public final void w(bia biaVar, int i) {
        w7f w7fVar = (w7f) this.b;
        w7fVar.h = (af1) biaVar;
        w7f.a(w7fVar, i);
    }

    @Override
    public final void y(bia biaVar, int i) {
        w7f w7fVar = (w7f) this.b;
        w7fVar.h = (af1) biaVar;
        w7f.a(w7fVar, i);
    }

    public cjd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
