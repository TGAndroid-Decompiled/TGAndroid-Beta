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
public final class awd implements iq9, q0e, dl6, OnCompleteListener, yra {
    public final byte a;
    public final Object b;

    public awd(fj4 fj4Var, String[] strArr) {
        this.a = (byte) 6;
        this.b = strArr;
    }

    @Override
    public final void a(rqa rqaVar, int i) {
        jjf jjfVar = (jjf) this.b;
        jjfVar.h = (pg1) rqaVar;
        jjf.a(jjfVar, i);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                rh8 rh8Var = (rh8) obj3;
                jxd jxdVar = (jxd) obj;
                Bundle B = jxdVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                axd axdVar = new axd((TaskCompletionSource) obj2, (byte) 0);
                try {
                    z3g z3gVar = (z3g) jxdVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = i8e.a;
                    obtain.writeInt(1);
                    rh8Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(axdVar);
                    z3gVar.a.transact(19, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    axdVar.R(Status.h, null);
                    return;
                }
            case 2:
            case 4:
            case 5:
            default:
                l46 l46Var = new l46((TaskCompletionSource) obj2, (byte) 1);
                jq jqVar = new jq(new tu2(-1, -1, 0, true), false);
                jqVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = y7e.a;
                obtain2.writeStrongBinder(l46Var);
                y7e.b(obtain2, (GetCredentialRequest) obj3);
                y7e.b(obtain2, jqVar);
                ((rv5) ((tv5) ((jy5) obj).k())).a(obtain2, 1);
                return;
            case 3:
                duf dufVar = (duf) ((zee) obj).k();
                qbe qbeVar = new qbe((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = dufVar.R();
                int i3 = z7e.a;
                R.writeInt(1);
                ((uq6) obj3).writeToParcel(R, 0);
                z7e.c(R, qbeVar);
                R.writeString(null);
                dufVar.V(R, 63);
                return;
            case 6:
                hjf hjfVar = new hjf((TaskCompletionSource) obj2, (byte) 0);
                zyd zydVar = (zyd) ((jwf) obj).k();
                Parcel R2 = zydVar.R();
                r7e.d(R2, hjfVar);
                R2.writeStringArray((String[]) obj3);
                zydVar.W(R2, 5);
                return;
            case 7:
                xdf xdfVar = new xdf((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = g8e.a;
                obtain3.writeStrongBinder(xdfVar);
                obtain3.writeInt(1);
                ((z16) obj3).writeToParcel(obtain3, 0);
                ((wpe) ((drf) obj).k()).a(obtain3, 1);
                return;
        }
    }

    @Override
    public final void b(rqa rqaVar) {
        pr6 pr6Var = jjf.j;
        pr6Var.b("onSessionStarting", new Object[0]);
        jjf jjfVar = (jjf) this.b;
        jjfVar.h = (pg1) rqaVar;
        if (jjfVar.g != null) {
            Log.w(pr6Var.a, pr6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        jjfVar.d();
        irf irfVar = jjfVar.c;
        rnf rnfVar = jjfVar.g;
        bvf b = irfVar.b(rnfVar);
        if (rnfVar.j == 1) {
            puf m = quf.m(b.d());
            m.c();
            quf.r((quf) m.b, 17);
            b.e((quf) m.a());
        }
        jjfVar.a.a((dvf) b.a(), 221);
    }

    @Override
    public final void c(Object obj) {
        cl6 cl6Var;
        ic5 ic5Var = (ic5) obj;
        tz tzVar = ((nde) this.b).b;
        synchronized (tzVar) {
            tzVar.b = false;
            cl6Var = ((el6) tzVar.c).b;
        }
        if (cl6Var != null) {
            ((fj4) tzVar.d).c(cl6Var, 2441);
        }
    }

    @Override
    public final void d(rqa rqaVar, int i) {
        jjf.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        jjf jjfVar = (jjf) this.b;
        jjfVar.h = (pg1) rqaVar;
        jjfVar.c();
        rjf.h(jjfVar.g);
        jjfVar.a.a(jjfVar.c.a(jjfVar.g, i), 225);
        jjf.b(jjfVar);
        jjfVar.e.removeCallbacks(jjfVar.d);
    }

    @Override
    public final void e(rqa rqaVar) {
        ((jjf) this.b).h = (pg1) rqaVar;
    }

    @Override
    public final void f(rqa rqaVar, boolean z) {
        jjf.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        jjf jjfVar = (jjf) this.b;
        jjfVar.h = (pg1) rqaVar;
        jjfVar.c();
        rjf.h(jjfVar.g);
        bvf b = jjfVar.c.b(jjfVar.g);
        puf m = quf.m(b.d());
        m.c();
        quf.p((quf) m.b, z);
        b.c();
        dvf.p((dvf) b.b, (quf) m.a());
        jjfVar.a.a((dvf) b.a(), 227);
        jjf.b(jjfVar);
        jjfVar.e();
    }

    @Override
    public final void j(rqa rqaVar, int i) {
        jjf jjfVar = (jjf) this.b;
        jjfVar.h = (pg1) rqaVar;
        jjf.a(jjfVar, i);
    }

    @Override
    public final void k(rqa rqaVar, int i) {
        jjf jjfVar = (jjf) this.b;
        jjfVar.h = (pg1) rqaVar;
        jjf.a(jjfVar, i);
    }

    @Override
    public final void l(String str, long j, long j2, long j3) {
        w4e w4eVar = (w4e) this.b;
        try {
            w4eVar.a(new f4e(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            pr6 pr6Var = lq9.k;
            Log.e(pr6Var.a, pr6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = w4eVar.q.i.iterator();
        while (it.hasNext()) {
            ((kq9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override
    public final void m(java.lang.String r13, long r14, int r16, defpackage.dod r17, long r18, long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.awd.m(java.lang.String, long, int, dod, long, long):void");
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                ((CountDownLatch) obj).countDown();
                return;
            default:
                pg1.h((pg1) ((gxd) obj).c, "joinApplication", task);
                return;
        }
    }

    @Override
    public final void w(defpackage.rqa r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.awd.w(rqa, java.lang.String):void");
    }

    @Override
    public final void z(rqa rqaVar, String str) {
        jjf.j.b("onSessionStarted with sessionId = %s", str);
        jjf jjfVar = (jjf) this.b;
        jjfVar.h = (pg1) rqaVar;
        jjfVar.c();
        rnf rnfVar = jjfVar.g;
        rnfVar.f = str;
        jjfVar.a.a((dvf) jjfVar.c.b(rnfVar).a(), 222);
        jjf.b(jjfVar);
        jjfVar.e();
    }

    public awd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
