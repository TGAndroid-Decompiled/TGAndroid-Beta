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
public final class rid implements fhd, oi9, pod, ne6, OnCompleteListener, eja {
    public final byte a;
    public final Object b;

    public rid(ne4 ne4Var, String[] strArr) {
        this.a = (byte) 7;
        this.b = strArr;
    }

    @Override
    public final void C(defpackage.xha r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rid.C(xha, java.lang.String):void");
    }

    @Override
    public final void D(xha xhaVar, String str) {
        k7f.j.b("onSessionStarted with sessionId = %s", str);
        k7f k7fVar = (k7f) this.b;
        k7fVar.h = (af1) xhaVar;
        k7fVar.c();
        tbf tbfVar = k7fVar.g;
        tbfVar.f = str;
        k7fVar.a.a((fjf) k7fVar.c.b(tbfVar).a(), 222);
        k7f.b(k7fVar);
        k7fVar.e();
    }

    @Override
    public final void a(mv2 mv2Var) {
        tid tidVar = (tid) this.b;
        ReentrantLock reentrantLock = tidVar.o;
        reentrantLock.lock();
        try {
            tidVar.l = mv2Var;
            tidVar.j();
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
                ia8 ia8Var = (ia8) obj3;
                eld eldVar = (eld) obj;
                Bundle B = eldVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                vkd vkdVar = new vkd((TaskCompletionSource) obj2, (byte) 0);
                try {
                    csf csfVar = (csf) eldVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = hwd.a;
                    obtain.writeInt(1);
                    ia8Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(vkdVar);
                    csfVar.a.transact(19, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    vkdVar.R(Status.h, null);
                    return;
                }
            case 3:
            case 5:
            case 6:
            default:
                zx5 zx5Var = new zx5((TaskCompletionSource) obj2, (byte) 1);
                ip ipVar = new ip(new ns2(-1, -1, 0, true), false);
                ipVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = xvd.a;
                obtain2.writeStrongBinder(zx5Var);
                xvd.b(obtain2, (GetCredentialRequest) obj3);
                xvd.b(obtain2, ipVar);
                ((rp5) ((tp5) ((js5) obj).k())).a(obtain2, 1);
                return;
            case 4:
                fif fifVar = (fif) ((y2e) obj).k();
                pzd pzdVar = new pzd((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = fifVar.R();
                int i3 = yvd.a;
                R.writeInt(1);
                ((ek6) obj3).writeToParcel(R, 0);
                yvd.c(R, pzdVar);
                R.writeString(null);
                fifVar.V(R, 63);
                return;
            case 7:
                i7f i7fVar = new i7f((TaskCompletionSource) obj2, (byte) 0);
                xmd xmdVar = (xmd) ((kkf) obj).k();
                Parcel R2 = xmdVar.R();
                qvd.d(R2, i7fVar);
                R2.writeStringArray((String[]) obj3);
                xmdVar.W(R2, 5);
                return;
            case 8:
                y1f y1fVar = new y1f((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = fwd.a;
                obtain3.writeStrongBinder(y1fVar);
                obtain3.writeInt(1);
                ((wv5) obj3).writeToParcel(obtain3, 0);
                ((wde) ((fff) obj).k()).a(obtain3, 1);
                return;
        }
    }

    @Override
    public final void b(Object obj) {
        me6 me6Var;
        k65 k65Var = (k65) obj;
        oy oyVar = ((m1e) this.b).b;
        synchronized (oyVar) {
            oyVar.b = false;
            me6Var = ((oe6) oyVar.c).b;
        }
        if (me6Var != null) {
            ((ne4) oyVar.d).c(me6Var, 2441);
        }
    }

    @Override
    public final void c(int i) {
        mv2 mv2Var;
        tid tidVar = (tid) this.b;
        ReentrantLock reentrantLock = tidVar.o;
        reentrantLock.lock();
        try {
            if (!tidVar.n && (mv2Var = tidVar.m) != null && mv2Var.c()) {
                tidVar.n = true;
                tidVar.e.onConnectionSuspended(i);
            } else {
                tidVar.n = false;
                tidVar.b.c(i);
                tidVar.m = null;
                tidVar.l = null;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void d(Bundle bundle) {
        tid tidVar = (tid) this.b;
        ReentrantLock reentrantLock = tidVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = tidVar.k;
            if (bundle2 == null) {
                tidVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            tidVar.l = mv2.f;
            tidVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void f(xha xhaVar, int i) {
        k7f k7fVar = (k7f) this.b;
        k7fVar.h = (af1) xhaVar;
        k7f.a(k7fVar, i);
    }

    @Override
    public final void g(java.lang.String r13, long r14, int r16, defpackage.bod r17, long r18, long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rid.g(java.lang.String, long, int, bod, long, long):void");
    }

    @Override
    public final void h(String str, long j, long j2, long j3) {
        wsd wsdVar = (wsd) this.b;
        try {
            wsdVar.a(new fsd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            zk6 zk6Var = ri9.k;
            Log.e(zk6Var.a, zk6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = wsdVar.q.i.iterator();
        while (it.hasNext()) {
            ((qi9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override
    public final void j(xha xhaVar) {
        zk6 zk6Var = k7f.j;
        zk6Var.b("onSessionStarting", new Object[0]);
        k7f k7fVar = (k7f) this.b;
        k7fVar.h = (af1) xhaVar;
        if (k7fVar.g != null) {
            Log.w(zk6Var.a, zk6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        k7fVar.d();
        kff kffVar = k7fVar.c;
        tbf tbfVar = k7fVar.g;
        djf b = kffVar.b(tbfVar);
        if (tbfVar.j == 1) {
            rif m = sif.m(b.d());
            m.c();
            sif.r((sif) m.b, 17);
            b.e((sif) m.a());
        }
        k7fVar.a.a((fjf) b.a(), 221);
    }

    @Override
    public final void l(xha xhaVar, int i) {
        k7f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        k7f k7fVar = (k7f) this.b;
        k7fVar.h = (af1) xhaVar;
        k7fVar.c();
        z6f.h(k7fVar.g);
        k7fVar.a.a(k7fVar.c.a(k7fVar.g, i), 225);
        k7f.b(k7fVar);
        k7fVar.e.removeCallbacks(k7fVar.d);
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
                af1.h((af1) ((bld) obj).c, "joinApplication", task);
                return;
        }
    }

    @Override
    public final void r(xha xhaVar) {
        ((k7f) this.b).h = (af1) xhaVar;
    }

    @Override
    public final void u(xha xhaVar, boolean z) {
        k7f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        k7f k7fVar = (k7f) this.b;
        k7fVar.h = (af1) xhaVar;
        k7fVar.c();
        z6f.h(k7fVar.g);
        djf b = k7fVar.c.b(k7fVar.g);
        rif m = sif.m(b.d());
        m.c();
        sif.p((sif) m.b, z);
        b.c();
        fjf.p((fjf) b.b, (sif) m.a());
        k7fVar.a.a((fjf) b.a(), 227);
        k7f.b(k7fVar);
        k7fVar.e();
    }

    @Override
    public final void w(xha xhaVar, int i) {
        k7f k7fVar = (k7f) this.b;
        k7fVar.h = (af1) xhaVar;
        k7f.a(k7fVar, i);
    }

    @Override
    public final void y(xha xhaVar, int i) {
        k7f k7fVar = (k7f) this.b;
        k7fVar.h = (af1) xhaVar;
        k7f.a(k7fVar, i);
    }

    public rid(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
