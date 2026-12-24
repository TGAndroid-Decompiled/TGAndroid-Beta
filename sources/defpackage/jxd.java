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
public final class jxd implements ir9, z1e, fl6, OnCompleteListener, ysa {
    public final byte a;
    public final Object b;

    public jxd(hj4 hj4Var, String[] strArr) {
        this.a = (byte) 6;
        this.b = strArr;
    }

    @Override
    public final void a(rra rraVar, int i) {
        skf skfVar = (skf) this.b;
        skfVar.h = (rg1) rraVar;
        skf.a(skfVar, i);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                ri8 ri8Var = (ri8) obj3;
                syd sydVar = (syd) obj;
                Bundle B = sydVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                jyd jydVar = new jyd((TaskCompletionSource) obj2, (byte) 0);
                try {
                    i5g i5gVar = (i5g) sydVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = r9e.a;
                    obtain.writeInt(1);
                    ri8Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(jydVar);
                    i5gVar.a.transact(19, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    jydVar.R(Status.h, null);
                    return;
                }
            case 2:
            case 4:
            case 5:
            default:
                o46 o46Var = new o46((TaskCompletionSource) obj2, (byte) 1);
                jq jqVar = new jq(new vu2(-1, -1, 0, true), false);
                jqVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = h9e.a;
                obtain2.writeStrongBinder(o46Var);
                h9e.b(obtain2, (GetCredentialRequest) obj3);
                h9e.b(obtain2, jqVar);
                ((vv5) ((xv5) ((ny5) obj).k())).a(obtain2, 1);
                return;
            case 3:
                mvf mvfVar = (mvf) ((ige) obj).k();
                yce yceVar = new yce((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = mvfVar.R();
                int i3 = i9e.a;
                R.writeInt(1);
                ((xq6) obj3).writeToParcel(R, 0);
                i9e.c(R, yceVar);
                R.writeString(null);
                mvfVar.V(R, 63);
                return;
            case 6:
                qkf qkfVar = new qkf((TaskCompletionSource) obj2, (byte) 0);
                i0e i0eVar = (i0e) ((sxf) obj).k();
                Parcel R2 = i0eVar.R();
                a9e.d(R2, qkfVar);
                R2.writeStringArray((String[]) obj3);
                i0eVar.W(R2, 5);
                return;
            case 7:
                gff gffVar = new gff((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = p9e.a;
                obtain3.writeStrongBinder(gffVar);
                obtain3.writeInt(1);
                ((d26) obj3).writeToParcel(obtain3, 0);
                ((fre) ((msf) obj).k()).a(obtain3, 1);
                return;
        }
    }

    @Override
    public final void b(rra rraVar) {
        sr6 sr6Var = skf.j;
        sr6Var.b("onSessionStarting", new Object[0]);
        skf skfVar = (skf) this.b;
        skfVar.h = (rg1) rraVar;
        if (skfVar.g != null) {
            Log.w(sr6Var.a, sr6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        skfVar.d();
        rsf rsfVar = skfVar.c;
        apf apfVar = skfVar.g;
        kwf b = rsfVar.b(apfVar);
        if (apfVar.j == 1) {
            yvf m = zvf.m(b.d());
            m.c();
            zvf.r((zvf) m.b, 17);
            b.e((zvf) m.a());
        }
        skfVar.a.a((mwf) b.a(), 221);
    }

    @Override
    public final void c(Object obj) {
        el6 el6Var;
        lc5 lc5Var = (lc5) obj;
        tz tzVar = ((wee) this.b).b;
        synchronized (tzVar) {
            tzVar.b = false;
            el6Var = ((gl6) tzVar.c).b;
        }
        if (el6Var != null) {
            ((hj4) tzVar.d).c(el6Var, 2441);
        }
    }

    @Override
    public final void d(rra rraVar, int i) {
        skf.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        skf skfVar = (skf) this.b;
        skfVar.h = (rg1) rraVar;
        skfVar.c();
        zkf.h(skfVar.g);
        skfVar.a.a(skfVar.c.a(skfVar.g, i), 225);
        skf.b(skfVar);
        skfVar.e.removeCallbacks(skfVar.d);
    }

    @Override
    public final void e(rra rraVar) {
        ((skf) this.b).h = (rg1) rraVar;
    }

    @Override
    public final void f(rra rraVar, boolean z) {
        skf.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        skf skfVar = (skf) this.b;
        skfVar.h = (rg1) rraVar;
        skfVar.c();
        zkf.h(skfVar.g);
        kwf b = skfVar.c.b(skfVar.g);
        yvf m = zvf.m(b.d());
        m.c();
        zvf.p((zvf) m.b, z);
        b.c();
        mwf.p((mwf) b.b, (zvf) m.a());
        skfVar.a.a((mwf) b.a(), 227);
        skf.b(skfVar);
        skfVar.e();
    }

    @Override
    public final void j(rra rraVar, int i) {
        skf skfVar = (skf) this.b;
        skfVar.h = (rg1) rraVar;
        skf.a(skfVar, i);
    }

    @Override
    public final void k(rra rraVar, int i) {
        skf skfVar = (skf) this.b;
        skfVar.h = (rg1) rraVar;
        skf.a(skfVar, i);
    }

    @Override
    public final void l(String str, long j, long j2, long j3) {
        f6e f6eVar = (f6e) this.b;
        try {
            f6eVar.a(new o5e(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            sr6 sr6Var = lr9.k;
            Log.e(sr6Var.a, sr6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = f6eVar.q.i.iterator();
        while (it.hasNext()) {
            ((kr9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override
    public final void m(java.lang.String r13, long r14, int r16, defpackage.npd r17, long r18, long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jxd.m(java.lang.String, long, int, npd, long, long):void");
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
                rg1.h((rg1) ((pyd) obj).c, "joinApplication", task);
                return;
        }
    }

    @Override
    public final void w(defpackage.rra r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jxd.w(rra, java.lang.String):void");
    }

    @Override
    public final void z(rra rraVar, String str) {
        skf.j.b("onSessionStarted with sessionId = %s", str);
        skf skfVar = (skf) this.b;
        skfVar.h = (rg1) rraVar;
        skfVar.c();
        apf apfVar = skfVar.g;
        apfVar.f = str;
        skfVar.a.a((mwf) skfVar.c.b(apfVar).a(), 222);
        skf.b(skfVar);
        skfVar.e();
    }

    public jxd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
