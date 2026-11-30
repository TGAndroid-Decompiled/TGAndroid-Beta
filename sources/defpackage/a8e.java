package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CountDownLatch;
public final class a8e implements OnCompleteListener, hd9, vda {
    public final byte a;
    public final Object b;

    public a8e(sb4 sb4Var, String[] strArr) {
        this.a = (byte) 1;
        this.b = strArr;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                j1f j1fVar = new j1f((TaskCompletionSource) obj2, (byte) 0);
                vgd vgdVar = (vgd) ((kef) obj).k();
                Parcel R = vgdVar.R();
                ppd.d(R, j1fVar);
                R.writeStringArray((String[]) obj3);
                vgdVar.W(R, 5);
                return;
            case 2:
                zve zveVar = new zve((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i = eqd.a;
                obtain.writeStrongBinder(zveVar);
                obtain.writeInt(1);
                ((sr5) obj3).writeToParcel(obtain, 0);
                ((v7e) ((f9f) obj).k()).a(obtain, 1);
                return;
            default:
                vt5 vt5Var = new vt5((TaskCompletionSource) obj2, (byte) 1);
                io ioVar = new io(new mq2(-1, -1, 0, true), false);
                ioVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = wpd.a;
                obtain2.writeStrongBinder(vt5Var);
                wpd.b(obtain2, (GetCredentialRequest) obj3);
                wpd.b(obtain2, ioVar);
                ((nl5) ((pl5) ((fo5) obj).k())).a(obtain2, 1);
                return;
        }
    }

    @Override
    public final void c(oca ocaVar, int i) {
        l1f l1fVar = (l1f) this.b;
        l1fVar.h = (od1) ocaVar;
        l1f.a(l1fVar, i);
    }

    @Override
    public final void d(oca ocaVar) {
        rg6 rg6Var = l1f.j;
        rg6Var.b("onSessionStarting", new Object[0]);
        l1f l1fVar = (l1f) this.b;
        l1fVar.h = (od1) ocaVar;
        if (l1fVar.g != null) {
            Log.w(rg6Var.a, rg6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        l1fVar.d();
        k9f k9fVar = l1fVar.c;
        t5f t5fVar = l1fVar.g;
        cdf b = k9fVar.b(t5fVar);
        if (t5fVar.j == 1) {
            rcf m = scf.m(b.d());
            m.c();
            scf.r((scf) m.b, 17);
            b.e((scf) m.a());
        }
        l1fVar.a.a((edf) b.a(), 221);
    }

    @Override
    public final void e(oca ocaVar, int i) {
        l1f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        l1f l1fVar = (l1f) this.b;
        l1fVar.h = (od1) ocaVar;
        l1fVar.c();
        r0f.h(l1fVar.g);
        l1fVar.a.a(l1fVar.c.a(l1fVar.g, i), 225);
        l1f.b(l1fVar);
        l1fVar.e.removeCallbacks(l1fVar.d);
    }

    @Override
    public final void h(oca ocaVar) {
        ((l1f) this.b).h = (od1) ocaVar;
    }

    @Override
    public final void j(oca ocaVar, boolean z) {
        l1f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        l1f l1fVar = (l1f) this.b;
        l1fVar.h = (od1) ocaVar;
        l1fVar.c();
        r0f.h(l1fVar.g);
        cdf b = l1fVar.c.b(l1fVar.g);
        rcf m = scf.m(b.d());
        m.c();
        scf.p((scf) m.b, z);
        b.c();
        edf.p((edf) b.b, (scf) m.a());
        l1fVar.a.a((edf) b.a(), 227);
        l1f.b(l1fVar);
        l1fVar.e();
    }

    @Override
    public final void l(oca ocaVar, int i) {
        l1f l1fVar = (l1f) this.b;
        l1fVar.h = (od1) ocaVar;
        l1f.a(l1fVar, i);
    }

    @Override
    public final void m(oca ocaVar, int i) {
        l1f l1fVar = (l1f) this.b;
        l1fVar.h = (od1) ocaVar;
        l1f.a(l1fVar, i);
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((CountDownLatch) obj).countDown();
                return;
            default:
                od1.h((od1) ((zed) obj).c, "joinApplication", task);
                return;
        }
    }

    @Override
    public final void p(defpackage.oca r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a8e.p(oca, java.lang.String):void");
    }

    @Override
    public final void q(oca ocaVar, String str) {
        l1f.j.b("onSessionStarted with sessionId = %s", str);
        l1f l1fVar = (l1f) this.b;
        l1fVar.h = (od1) ocaVar;
        l1fVar.c();
        t5f t5fVar = l1fVar.g;
        t5fVar.f = str;
        l1fVar.a.a((edf) l1fVar.c.b(t5fVar).a(), 222);
        l1f.b(l1fVar);
        l1fVar.e();
    }

    public a8e(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
