package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CountDownLatch;
public final class u6e implements OnCompleteListener, kc9, vca {
    public final byte a;
    public final Object b;

    public u6e(tb4 tb4Var, String[] strArr) {
        this.a = (byte) 1;
        this.b = strArr;
    }

    @Override
    public final void a(oba obaVar, int i) {
        e0f e0fVar = (e0f) this.b;
        e0fVar.h = (ne1) obaVar;
        e0f.a(e0fVar, i);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                c0f c0fVar = new c0f((TaskCompletionSource) obj2, (byte) 0);
                pfd pfdVar = (pfd) ((edf) obj).k();
                Parcel R = pfdVar.R();
                jod.d(R, c0fVar);
                R.writeStringArray((String[]) obj3);
                pfdVar.W(R, 5);
                return;
            case 2:
                sue sueVar = new sue((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i = yod.a;
                obtain.writeStrongBinder(sueVar);
                obtain.writeInt(1);
                ((kr5) obj3).writeToParcel(obtain, 0);
                ((p6e) ((z7f) obj).k()).a(obtain, 1);
                return;
            default:
                nt5 nt5Var = new nt5((TaskCompletionSource) obj2, (byte) 1);
                ip ipVar = new ip(new ir2(-1, -1, 0, true), false);
                ipVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = qod.a;
                obtain2.writeStrongBinder(nt5Var);
                qod.b(obtain2, (GetCredentialRequest) obj3);
                qod.b(obtain2, ipVar);
                ((el5) ((gl5) ((wn5) obj).k())).a(obtain2, 1);
                return;
        }
    }

    @Override
    public final void b(oba obaVar) {
        hg6 hg6Var = e0f.j;
        hg6Var.b("onSessionStarting", new Object[0]);
        e0f e0fVar = (e0f) this.b;
        e0fVar.h = (ne1) obaVar;
        if (e0fVar.g != null) {
            Log.w(hg6Var.a, hg6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        e0fVar.d();
        e8f e8fVar = e0fVar.c;
        n4f n4fVar = e0fVar.g;
        wbf b = e8fVar.b(n4fVar);
        if (n4fVar.j == 1) {
            kbf m = lbf.m(b.d());
            m.c();
            lbf.r((lbf) m.b, 17);
            b.e((lbf) m.a());
        }
        e0fVar.a.a((ybf) b.a(), 221);
    }

    @Override
    public final void d(oba obaVar, int i) {
        e0f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        e0f e0fVar = (e0f) this.b;
        e0fVar.h = (ne1) obaVar;
        e0fVar.c();
        hze.h(e0fVar.g);
        e0fVar.a.a(e0fVar.c.a(e0fVar.g, i), 225);
        e0f.b(e0fVar);
        e0fVar.e.removeCallbacks(e0fVar.d);
    }

    @Override
    public final void e(oba obaVar) {
        ((e0f) this.b).h = (ne1) obaVar;
    }

    @Override
    public final void f(oba obaVar, boolean z) {
        e0f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        e0f e0fVar = (e0f) this.b;
        e0fVar.h = (ne1) obaVar;
        e0fVar.c();
        hze.h(e0fVar.g);
        wbf b = e0fVar.c.b(e0fVar.g);
        kbf m = lbf.m(b.d());
        m.c();
        lbf.p((lbf) m.b, z);
        b.c();
        ybf.p((ybf) b.b, (lbf) m.a());
        e0fVar.a.a((ybf) b.a(), 227);
        e0f.b(e0fVar);
        e0fVar.e();
    }

    @Override
    public final void j(oba obaVar, int i) {
        e0f e0fVar = (e0f) this.b;
        e0fVar.h = (ne1) obaVar;
        e0f.a(e0fVar, i);
    }

    @Override
    public final void k(oba obaVar, int i) {
        e0f e0fVar = (e0f) this.b;
        e0fVar.h = (ne1) obaVar;
        e0f.a(e0fVar, i);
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
                ne1.h((ne1) ((tdd) obj).c, "joinApplication", task);
                return;
        }
    }

    @Override
    public final void p(defpackage.oba r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u6e.p(oba, java.lang.String):void");
    }

    @Override
    public final void q(oba obaVar, String str) {
        e0f.j.b("onSessionStarted with sessionId = %s", str);
        e0f e0fVar = (e0f) this.b;
        e0fVar.h = (ne1) obaVar;
        e0fVar.c();
        n4f n4fVar = e0fVar.g;
        n4fVar.f = str;
        e0fVar.a.a((ybf) e0fVar.c.b(n4fVar).a(), 222);
        e0f.b(e0fVar);
        e0fVar.e();
    }

    public u6e(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
