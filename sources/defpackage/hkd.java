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
public final class hkd implements hg9, gmd, ic6, OnCompleteListener, wga {
    public final byte a;
    public final Object b;

    public hkd(sd4 sd4Var, String[] strArr) {
        this.a = (byte) 5;
        this.b = strArr;
    }

    @Override
    public final void a(pfa pfaVar, int i) {
        c5f c5fVar = (c5f) this.b;
        c5fVar.h = (ne1) pfaVar;
        c5f.a(c5fVar, i);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                e88 e88Var = (e88) obj3;
                tid tidVar = (tid) obj;
                Bundle B = tidVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                kid kidVar = new kid((TaskCompletionSource) obj2, (byte) 0);
                try {
                    spf spfVar = (spf) tidVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = ztd.a;
                    obtain.writeInt(1);
                    e88Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(kidVar);
                    spfVar.a.transact(19, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    kidVar.R(Status.h, null);
                    return;
                }
            case 1:
            case 3:
            case 4:
            default:
                wv5 wv5Var = new wv5((TaskCompletionSource) obj2, (byte) 1);
                vo voVar = new vo(new tr2(-1, -1, 0, true), false);
                voVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = ptd.a;
                obtain2.writeStrongBinder(wv5Var);
                ptd.b(obtain2, (GetCredentialRequest) obj3);
                ptd.b(obtain2, voVar);
                ((nn5) ((pn5) ((eq5) obj).k())).a(obtain2, 1);
                return;
            case 2:
                wff wffVar = (wff) ((q0e) obj).k();
                gxd gxdVar = new gxd((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = wffVar.R();
                int i3 = qtd.a;
                R.writeInt(1);
                ((zh6) obj3).writeToParcel(R, 0);
                qtd.c(R, gxdVar);
                R.writeString(null);
                wffVar.V(R, 63);
                return;
            case 5:
                a5f a5fVar = new a5f((TaskCompletionSource) obj2, (byte) 0);
                nkd nkdVar = (nkd) ((bif) obj).k();
                Parcel R2 = nkdVar.R();
                itd.d(R2, a5fVar);
                R2.writeStringArray((String[]) obj3);
                nkdVar.W(R2, 5);
                return;
            case 6:
                qze qzeVar = new qze((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = xtd.a;
                obtain3.writeStrongBinder(qzeVar);
                obtain3.writeInt(1);
                ((rt5) obj3).writeToParcel(obtain3, 0);
                ((nbe) ((wcf) obj).k()).a(obtain3, 1);
                return;
        }
    }

    @Override
    public final void b(pfa pfaVar) {
        ui6 ui6Var = c5f.j;
        ui6Var.b("onSessionStarting", new Object[0]);
        c5f c5fVar = (c5f) this.b;
        c5fVar.h = (ne1) pfaVar;
        if (c5fVar.g != null) {
            Log.w(ui6Var.a, ui6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        c5fVar.d();
        bdf bdfVar = c5fVar.c;
        k9f k9fVar = c5fVar.g;
        ugf b = bdfVar.b(k9fVar);
        if (k9fVar.j == 1) {
            igf m = jgf.m(b.d());
            m.c();
            jgf.r((jgf) m.b, 17);
            b.e((jgf) m.a());
        }
        c5fVar.a.a((wgf) b.a(), 221);
    }

    @Override
    public final void c(pfa pfaVar, int i) {
        c5f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        c5f c5fVar = (c5f) this.b;
        c5fVar.h = (ne1) pfaVar;
        c5fVar.c();
        n4f.h(c5fVar.g);
        c5fVar.a.a(c5fVar.c.a(c5fVar.g, i), 225);
        c5f.b(c5fVar);
        c5fVar.e.removeCallbacks(c5fVar.d);
    }

    @Override
    public final void d(Object obj) {
        hc6 hc6Var;
        k45 k45Var = (k45) obj;
        ey eyVar = ((dzd) this.b).b;
        synchronized (eyVar) {
            eyVar.b = false;
            hc6Var = ((jc6) eyVar.c).b;
        }
        if (hc6Var != null) {
            ((sd4) eyVar.d).c(hc6Var, 2441);
        }
    }

    @Override
    public final void e(pfa pfaVar) {
        ((c5f) this.b).h = (ne1) pfaVar;
    }

    @Override
    public final void f(java.lang.String r13, long r14, int r16, defpackage.rld r17, long r18, long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hkd.f(java.lang.String, long, int, rld, long, long):void");
    }

    @Override
    public final void h(pfa pfaVar, boolean z) {
        c5f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        c5f c5fVar = (c5f) this.b;
        c5fVar.h = (ne1) pfaVar;
        c5fVar.c();
        n4f.h(c5fVar.g);
        ugf b = c5fVar.c.b(c5fVar.g);
        igf m = jgf.m(b.d());
        m.c();
        jgf.p((jgf) m.b, z);
        b.c();
        wgf.p((wgf) b.b, (jgf) m.a());
        c5fVar.a.a((wgf) b.a(), 227);
        c5f.b(c5fVar);
        c5fVar.e();
    }

    @Override
    public final void i(String str, long j, long j2, long j3) {
        oqd oqdVar = (oqd) this.b;
        try {
            oqdVar.a(new xpd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            ui6 ui6Var = kg9.k;
            Log.e(ui6Var.a, ui6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = oqdVar.q.i.iterator();
        while (it.hasNext()) {
            ((jg9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override
    public final void j(pfa pfaVar, int i) {
        c5f c5fVar = (c5f) this.b;
        c5fVar.h = (ne1) pfaVar;
        c5f.a(c5fVar, i);
    }

    @Override
    public final void m(pfa pfaVar, int i) {
        c5f c5fVar = (c5f) this.b;
        c5fVar.h = (ne1) pfaVar;
        c5f.a(c5fVar, i);
    }

    @Override
    public final void o(defpackage.pfa r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hkd.o(pfa, java.lang.String):void");
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ((CountDownLatch) obj).countDown();
                return;
            default:
                ne1.h((ne1) ((qid) obj).c, "joinApplication", task);
                return;
        }
    }

    @Override
    public final void p(pfa pfaVar, String str) {
        c5f.j.b("onSessionStarted with sessionId = %s", str);
        c5f c5fVar = (c5f) this.b;
        c5fVar.h = (ne1) pfaVar;
        c5fVar.c();
        k9f k9fVar = c5fVar.g;
        k9fVar.f = str;
        c5fVar.a.a((wgf) c5fVar.c.b(k9fVar).a(), 222);
        c5f.b(c5fVar);
        c5fVar.e();
    }

    public hkd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
