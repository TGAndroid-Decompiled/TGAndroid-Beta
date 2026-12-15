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
public final class ejd implements shd, ui9, dpd, se6, OnCompleteListener, kja {
    public final byte a;
    public final Object b;

    public ejd(qe4 qe4Var, String[] strArr) {
        this.a = (byte) 7;
        this.b = strArr;
    }

    @Override
    public final void C(defpackage.dia r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ejd.C(dia, java.lang.String):void");
    }

    @Override
    public final void D(dia diaVar, String str) {
        y7f.j.b("onSessionStarted with sessionId = %s", str);
        y7f y7fVar = (y7f) this.b;
        y7fVar.h = (af1) diaVar;
        y7fVar.c();
        hcf hcfVar = y7fVar.g;
        hcfVar.f = str;
        y7fVar.a.a((tjf) y7fVar.c.b(hcfVar).a(), 222);
        y7f.b(y7fVar);
        y7fVar.e();
    }

    @Override
    public final void a(mv2 mv2Var) {
        gjd gjdVar = (gjd) this.b;
        ReentrantLock reentrantLock = gjdVar.o;
        reentrantLock.lock();
        try {
            gjdVar.l = mv2Var;
            gjdVar.j();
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
                oa8 oa8Var = (oa8) obj3;
                rld rldVar = (rld) obj;
                Bundle B = rldVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                ild ildVar = new ild((TaskCompletionSource) obj2, (byte) 0);
                try {
                    qsf qsfVar = (qsf) rldVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = vwd.a;
                    obtain.writeInt(1);
                    oa8Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(ildVar);
                    qsfVar.a.transact(19, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    ildVar.R(Status.h, null);
                    return;
                }
            case 3:
            case 5:
            case 6:
            default:
                ey5 ey5Var = new ey5((TaskCompletionSource) obj2, (byte) 1);
                ip ipVar = new ip(new ns2(-1, -1, 0, true), false);
                ipVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = lwd.a;
                obtain2.writeStrongBinder(ey5Var);
                lwd.b(obtain2, (GetCredentialRequest) obj3);
                lwd.b(obtain2, ipVar);
                ((wp5) ((yp5) ((os5) obj).k())).a(obtain2, 1);
                return;
            case 4:
                tif tifVar = (tif) ((m3e) obj).k();
                d0e d0eVar = new d0e((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = tifVar.R();
                int i3 = mwd.a;
                R.writeInt(1);
                ((jk6) obj3).writeToParcel(R, 0);
                mwd.c(R, d0eVar);
                R.writeString(null);
                tifVar.V(R, 63);
                return;
            case 7:
                w7f w7fVar = new w7f((TaskCompletionSource) obj2, (byte) 0);
                knd kndVar = (knd) ((ykf) obj).k();
                Parcel R2 = kndVar.R();
                ewd.d(R2, w7fVar);
                R2.writeStringArray((String[]) obj3);
                kndVar.W(R2, 5);
                return;
            case 8:
                m2f m2fVar = new m2f((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = twd.a;
                obtain3.writeStrongBinder(m2fVar);
                obtain3.writeInt(1);
                ((bw5) obj3).writeToParcel(obtain3, 0);
                ((kee) ((tff) obj).k()).a(obtain3, 1);
                return;
        }
    }

    @Override
    public final void b(Object obj) {
        re6 re6Var;
        p65 p65Var = (p65) obj;
        oy oyVar = ((a2e) this.b).b;
        synchronized (oyVar) {
            oyVar.b = false;
            re6Var = ((te6) oyVar.c).b;
        }
        if (re6Var != null) {
            ((qe4) oyVar.d).c(re6Var, 2441);
        }
    }

    @Override
    public final void c(int i) {
        mv2 mv2Var;
        gjd gjdVar = (gjd) this.b;
        ReentrantLock reentrantLock = gjdVar.o;
        reentrantLock.lock();
        try {
            if (!gjdVar.n && (mv2Var = gjdVar.m) != null && mv2Var.c()) {
                gjdVar.n = true;
                gjdVar.e.onConnectionSuspended(i);
            } else {
                gjdVar.n = false;
                gjdVar.b.c(i);
                gjdVar.m = null;
                gjdVar.l = null;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void d(Bundle bundle) {
        gjd gjdVar = (gjd) this.b;
        ReentrantLock reentrantLock = gjdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = gjdVar.k;
            if (bundle2 == null) {
                gjdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            gjdVar.l = mv2.f;
            gjdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void f(dia diaVar, int i) {
        y7f y7fVar = (y7f) this.b;
        y7fVar.h = (af1) diaVar;
        y7f.a(y7fVar, i);
    }

    @Override
    public final void g(java.lang.String r13, long r14, int r16, defpackage.ood r17, long r18, long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ejd.g(java.lang.String, long, int, ood, long, long):void");
    }

    @Override
    public final void i(String str, long j, long j2, long j3) {
        ktd ktdVar = (ktd) this.b;
        try {
            ktdVar.a(new tsd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            el6 el6Var = xi9.k;
            Log.e(el6Var.a, el6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = ktdVar.q.i.iterator();
        while (it.hasNext()) {
            ((wi9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override
    public final void j(dia diaVar) {
        el6 el6Var = y7f.j;
        el6Var.b("onSessionStarting", new Object[0]);
        y7f y7fVar = (y7f) this.b;
        y7fVar.h = (af1) diaVar;
        if (y7fVar.g != null) {
            Log.w(el6Var.a, el6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        y7fVar.d();
        yff yffVar = y7fVar.c;
        hcf hcfVar = y7fVar.g;
        rjf b = yffVar.b(hcfVar);
        if (hcfVar.j == 1) {
            fjf m = gjf.m(b.d());
            m.c();
            gjf.r((gjf) m.b, 17);
            b.e((gjf) m.a());
        }
        y7fVar.a.a((tjf) b.a(), 221);
    }

    @Override
    public final void l(dia diaVar, int i) {
        y7f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        y7f y7fVar = (y7f) this.b;
        y7fVar.h = (af1) diaVar;
        y7fVar.c();
        n7f.h(y7fVar.g);
        y7fVar.a.a(y7fVar.c.a(y7fVar.g, i), 225);
        y7f.b(y7fVar);
        y7fVar.e.removeCallbacks(y7fVar.d);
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
                af1.h((af1) ((old) obj).c, "joinApplication", task);
                return;
        }
    }

    @Override
    public final void r(dia diaVar) {
        ((y7f) this.b).h = (af1) diaVar;
    }

    @Override
    public final void u(dia diaVar, boolean z) {
        y7f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        y7f y7fVar = (y7f) this.b;
        y7fVar.h = (af1) diaVar;
        y7fVar.c();
        n7f.h(y7fVar.g);
        rjf b = y7fVar.c.b(y7fVar.g);
        fjf m = gjf.m(b.d());
        m.c();
        gjf.p((gjf) m.b, z);
        b.c();
        tjf.p((tjf) b.b, (gjf) m.a());
        y7fVar.a.a((tjf) b.a(), 227);
        y7f.b(y7fVar);
        y7fVar.e();
    }

    @Override
    public final void w(dia diaVar, int i) {
        y7f y7fVar = (y7f) this.b;
        y7fVar.h = (af1) diaVar;
        y7f.a(y7fVar, i);
    }

    @Override
    public final void y(dia diaVar, int i) {
        y7f y7fVar = (y7f) this.b;
        y7fVar.h = (af1) diaVar;
        y7f.a(y7fVar, i);
    }

    public ejd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
