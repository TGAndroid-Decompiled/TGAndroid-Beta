package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class nhe implements cf9, pfa, OnCompleteListener {
    public final byte a;
    public final Object b;

    public nhe(jd4 jd4Var, String[] strArr) {
        this.a = (byte) 0;
        this.b = strArr;
    }

    @Override
    public final void a(iea ieaVar, int i) {
        m3f m3fVar = (m3f) this.b;
        m3fVar.h = (me1) ieaVar;
        m3f.a(m3fVar, i);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                k3f k3fVar = new k3f((TaskCompletionSource) obj2, (byte) 0);
                yid yidVar = (yid) ((ngf) obj).k();
                Parcel R = yidVar.R();
                trd.d(R, k3fVar);
                R.writeStringArray((String[]) obj3);
                yidVar.W(R, 5);
                return;
            case 1:
                aye ayeVar = new aye((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i = isd.a;
                obtain.writeStrongBinder(ayeVar);
                obtain.writeInt(1);
                ((jt5) obj3).writeToParcel(obtain, 0);
                ((y9e) ((ibf) obj).k()).a(obtain, 1);
                return;
            default:
                nv5 nv5Var = new nv5((TaskCompletionSource) obj2, (byte) 1);
                uo uoVar = new uo(new sr2(-1, -1, 0, true), false);
                uoVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = asd.a;
                obtain2.writeStrongBinder(nv5Var);
                asd.b(obtain2, (GetCredentialRequest) obj3);
                asd.b(obtain2, uoVar);
                ((fn5) ((hn5) ((wp5) obj).k())).a(obtain2, 1);
                return;
        }
    }

    @Override
    public final void b(iea ieaVar) {
        ji6 ji6Var = m3f.j;
        ji6Var.b("onSessionStarting", new Object[0]);
        m3f m3fVar = (m3f) this.b;
        m3fVar.h = (me1) ieaVar;
        if (m3fVar.g != null) {
            Log.w(ji6Var.a, ji6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        m3fVar.d();
        nbf nbfVar = m3fVar.c;
        v7f v7fVar = m3fVar.g;
        fff b = nbfVar.b(v7fVar);
        if (v7fVar.j == 1) {
            uef m = vef.m(b.d());
            m.c();
            vef.r((vef) m.b, 17);
            b.e((vef) m.a());
        }
        m3fVar.a.a((hff) b.a(), 221);
    }

    @Override
    public final void c(iea ieaVar, int i) {
        m3f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        m3f m3fVar = (m3f) this.b;
        m3fVar.h = (me1) ieaVar;
        m3fVar.c();
        v2f.h(m3fVar.g);
        m3fVar.a.a(m3fVar.c.a(m3fVar.g, i), 225);
        m3f.b(m3fVar);
        m3fVar.e.removeCallbacks(m3fVar.d);
    }

    @Override
    public final void d(iea ieaVar) {
        ((m3f) this.b).h = (me1) ieaVar;
    }

    @Override
    public final void f(iea ieaVar, boolean z) {
        m3f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        m3f m3fVar = (m3f) this.b;
        m3fVar.h = (me1) ieaVar;
        m3fVar.c();
        v2f.h(m3fVar.g);
        fff b = m3fVar.c.b(m3fVar.g);
        uef m = vef.m(b.d());
        m.c();
        vef.p((vef) m.b, z);
        b.c();
        hff.p((hff) b.b, (vef) m.a());
        m3fVar.a.a((hff) b.a(), 227);
        m3f.b(m3fVar);
        m3fVar.e();
    }

    @Override
    public final void j(iea ieaVar, int i) {
        m3f m3fVar = (m3f) this.b;
        m3fVar.h = (me1) ieaVar;
        m3f.a(m3fVar, i);
    }

    @Override
    public final void k(iea ieaVar, int i) {
        m3f m3fVar = (m3f) this.b;
        m3fVar.h = (me1) ieaVar;
        m3f.a(m3fVar, i);
    }

    @Override
    public final void m(defpackage.iea r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nhe.m(iea, java.lang.String):void");
    }

    @Override
    public final void o(iea ieaVar, String str) {
        m3f.j.b("onSessionStarted with sessionId = %s", str);
        m3f m3fVar = (m3f) this.b;
        m3fVar.h = (me1) ieaVar;
        m3fVar.c();
        v7f v7fVar = m3fVar.g;
        v7fVar.f = str;
        m3fVar.a.a((hff) m3fVar.c.b(v7fVar).a(), 222);
        m3f.b(m3fVar);
        m3fVar.e();
    }

    @Override
    public final void onComplete(Task task) {
        me1.h((me1) ((chd) this.b).c, "joinApplication", task);
    }

    public nhe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
