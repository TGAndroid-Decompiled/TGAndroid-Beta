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
public final class ajd implements ohd, ri9, zod, pe6, OnCompleteListener, hja {
    public final byte a;
    public final Object b;

    public ajd(pe4 pe4Var, String[] strArr) {
        this.a = (byte) 7;
        this.b = strArr;
    }

    @Override
    public final void C(defpackage.aia r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ajd.C(aia, java.lang.String):void");
    }

    @Override
    public final void D(aia aiaVar, String str) {
        u7f.j.b("onSessionStarted with sessionId = %s", str);
        u7f u7fVar = (u7f) this.b;
        u7fVar.h = (af1) aiaVar;
        u7fVar.c();
        dcf dcfVar = u7fVar.g;
        dcfVar.f = str;
        u7fVar.a.a((pjf) u7fVar.c.b(dcfVar).a(), 222);
        u7f.b(u7fVar);
        u7fVar.e();
    }

    @Override
    public final void a(mv2 mv2Var) {
        cjd cjdVar = (cjd) this.b;
        ReentrantLock reentrantLock = cjdVar.o;
        reentrantLock.lock();
        try {
            cjdVar.l = mv2Var;
            cjdVar.j();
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
                la8 la8Var = (la8) obj3;
                nld nldVar = (nld) obj;
                Bundle B = nldVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                eld eldVar = new eld((TaskCompletionSource) obj2, (byte) 0);
                try {
                    msf msfVar = (msf) nldVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = rwd.a;
                    obtain.writeInt(1);
                    la8Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(eldVar);
                    msfVar.a.transact(19, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    eldVar.R(Status.h, null);
                    return;
                }
            case 3:
            case 5:
            case 6:
            default:
                by5 by5Var = new by5((TaskCompletionSource) obj2, (byte) 1);
                ip ipVar = new ip(new ns2(-1, -1, 0, true), false);
                ipVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = hwd.a;
                obtain2.writeStrongBinder(by5Var);
                hwd.b(obtain2, (GetCredentialRequest) obj3);
                hwd.b(obtain2, ipVar);
                ((tp5) ((vp5) ((ls5) obj).k())).a(obtain2, 1);
                return;
            case 4:
                pif pifVar = (pif) ((i3e) obj).k();
                zzd zzdVar = new zzd((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = pifVar.R();
                int i3 = iwd.a;
                R.writeInt(1);
                ((gk6) obj3).writeToParcel(R, 0);
                iwd.c(R, zzdVar);
                R.writeString(null);
                pifVar.V(R, 63);
                return;
            case 7:
                s7f s7fVar = new s7f((TaskCompletionSource) obj2, (byte) 0);
                gnd gndVar = (gnd) ((ukf) obj).k();
                Parcel R2 = gndVar.R();
                awd.d(R2, s7fVar);
                R2.writeStringArray((String[]) obj3);
                gndVar.W(R2, 5);
                return;
            case 8:
                i2f i2fVar = new i2f((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = pwd.a;
                obtain3.writeStrongBinder(i2fVar);
                obtain3.writeInt(1);
                ((yv5) obj3).writeToParcel(obtain3, 0);
                ((gee) ((pff) obj).k()).a(obtain3, 1);
                return;
        }
    }

    @Override
    public final void b(Object obj) {
        oe6 oe6Var;
        m65 m65Var = (m65) obj;
        oy oyVar = ((w1e) this.b).b;
        synchronized (oyVar) {
            oyVar.b = false;
            oe6Var = ((qe6) oyVar.c).b;
        }
        if (oe6Var != null) {
            ((pe4) oyVar.d).c(oe6Var, 2441);
        }
    }

    @Override
    public final void c(int i) {
        mv2 mv2Var;
        cjd cjdVar = (cjd) this.b;
        ReentrantLock reentrantLock = cjdVar.o;
        reentrantLock.lock();
        try {
            if (!cjdVar.n && (mv2Var = cjdVar.m) != null && mv2Var.c()) {
                cjdVar.n = true;
                cjdVar.e.onConnectionSuspended(i);
            } else {
                cjdVar.n = false;
                cjdVar.b.c(i);
                cjdVar.m = null;
                cjdVar.l = null;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void d(Bundle bundle) {
        cjd cjdVar = (cjd) this.b;
        ReentrantLock reentrantLock = cjdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = cjdVar.k;
            if (bundle2 == null) {
                cjdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            cjdVar.l = mv2.f;
            cjdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void f(aia aiaVar, int i) {
        u7f u7fVar = (u7f) this.b;
        u7fVar.h = (af1) aiaVar;
        u7f.a(u7fVar, i);
    }

    @Override
    public final void g(java.lang.String r13, long r14, int r16, defpackage.kod r17, long r18, long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ajd.g(java.lang.String, long, int, kod, long, long):void");
    }

    @Override
    public final void i(String str, long j, long j2, long j3) {
        gtd gtdVar = (gtd) this.b;
        try {
            gtdVar.a(new psd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            bl6 bl6Var = ui9.k;
            Log.e(bl6Var.a, bl6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = gtdVar.q.i.iterator();
        while (it.hasNext()) {
            ((ti9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override
    public final void j(aia aiaVar) {
        bl6 bl6Var = u7f.j;
        bl6Var.b("onSessionStarting", new Object[0]);
        u7f u7fVar = (u7f) this.b;
        u7fVar.h = (af1) aiaVar;
        if (u7fVar.g != null) {
            Log.w(bl6Var.a, bl6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        u7fVar.d();
        uff uffVar = u7fVar.c;
        dcf dcfVar = u7fVar.g;
        njf b = uffVar.b(dcfVar);
        if (dcfVar.j == 1) {
            bjf m = cjf.m(b.d());
            m.c();
            cjf.r((cjf) m.b, 17);
            b.e((cjf) m.a());
        }
        u7fVar.a.a((pjf) b.a(), 221);
    }

    @Override
    public final void l(aia aiaVar, int i) {
        u7f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        u7f u7fVar = (u7f) this.b;
        u7fVar.h = (af1) aiaVar;
        u7fVar.c();
        j7f.h(u7fVar.g);
        u7fVar.a.a(u7fVar.c.a(u7fVar.g, i), 225);
        u7f.b(u7fVar);
        u7fVar.e.removeCallbacks(u7fVar.d);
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
                af1.h((af1) ((kld) obj).c, "joinApplication", task);
                return;
        }
    }

    @Override
    public final void r(aia aiaVar) {
        ((u7f) this.b).h = (af1) aiaVar;
    }

    @Override
    public final void u(aia aiaVar, boolean z) {
        u7f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        u7f u7fVar = (u7f) this.b;
        u7fVar.h = (af1) aiaVar;
        u7fVar.c();
        j7f.h(u7fVar.g);
        njf b = u7fVar.c.b(u7fVar.g);
        bjf m = cjf.m(b.d());
        m.c();
        cjf.p((cjf) m.b, z);
        b.c();
        pjf.p((pjf) b.b, (cjf) m.a());
        u7fVar.a.a((pjf) b.a(), 227);
        u7f.b(u7fVar);
        u7fVar.e();
    }

    @Override
    public final void w(aia aiaVar, int i) {
        u7f u7fVar = (u7f) this.b;
        u7fVar.h = (af1) aiaVar;
        u7f.a(u7fVar, i);
    }

    @Override
    public final void y(aia aiaVar, int i) {
        u7f u7fVar = (u7f) this.b;
        u7fVar.h = (af1) aiaVar;
        u7f.a(u7fVar, i);
    }

    public ajd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
