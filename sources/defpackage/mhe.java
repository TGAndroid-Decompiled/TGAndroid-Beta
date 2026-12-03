package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class mhe implements bf9, ofa, OnCompleteListener {
    public final byte a;
    public final Object b;

    public mhe(id4 id4Var, String[] strArr) {
        this.a = (byte) 0;
        this.b = strArr;
    }

    @Override
    public final void a(hea heaVar, int i) {
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (me1) heaVar;
        l3f.a(l3fVar, i);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                j3f j3fVar = new j3f((TaskCompletionSource) obj2, (byte) 0);
                xid xidVar = (xid) ((mgf) obj).k();
                Parcel R = xidVar.R();
                srd.d(R, j3fVar);
                R.writeStringArray((String[]) obj3);
                xidVar.W(R, 5);
                return;
            case 1:
                zxe zxeVar = new zxe((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i = hsd.a;
                obtain.writeStrongBinder(zxeVar);
                obtain.writeInt(1);
                ((it5) obj3).writeToParcel(obtain, 0);
                ((x9e) ((hbf) obj).k()).a(obtain, 1);
                return;
            default:
                mv5 mv5Var = new mv5((TaskCompletionSource) obj2, (byte) 1);
                uo uoVar = new uo(new sr2(-1, -1, 0, true), false);
                uoVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = zrd.a;
                obtain2.writeStrongBinder(mv5Var);
                zrd.b(obtain2, (GetCredentialRequest) obj3);
                zrd.b(obtain2, uoVar);
                ((en5) ((gn5) ((vp5) obj).k())).a(obtain2, 1);
                return;
        }
    }

    @Override
    public final void b(hea heaVar) {
        ii6 ii6Var = l3f.j;
        ii6Var.b("onSessionStarting", new Object[0]);
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (me1) heaVar;
        if (l3fVar.g != null) {
            Log.w(ii6Var.a, ii6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        l3fVar.d();
        mbf mbfVar = l3fVar.c;
        u7f u7fVar = l3fVar.g;
        eff b = mbfVar.b(u7fVar);
        if (u7fVar.j == 1) {
            tef m = uef.m(b.d());
            m.c();
            uef.r((uef) m.b, 17);
            b.e((uef) m.a());
        }
        l3fVar.a.a((gff) b.a(), 221);
    }

    @Override
    public final void c(hea heaVar, int i) {
        l3f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (me1) heaVar;
        l3fVar.c();
        u2f.h(l3fVar.g);
        l3fVar.a.a(l3fVar.c.a(l3fVar.g, i), 225);
        l3f.b(l3fVar);
        l3fVar.e.removeCallbacks(l3fVar.d);
    }

    @Override
    public final void d(hea heaVar) {
        ((l3f) this.b).h = (me1) heaVar;
    }

    @Override
    public final void f(hea heaVar, boolean z) {
        l3f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (me1) heaVar;
        l3fVar.c();
        u2f.h(l3fVar.g);
        eff b = l3fVar.c.b(l3fVar.g);
        tef m = uef.m(b.d());
        m.c();
        uef.p((uef) m.b, z);
        b.c();
        gff.p((gff) b.b, (uef) m.a());
        l3fVar.a.a((gff) b.a(), 227);
        l3f.b(l3fVar);
        l3fVar.e();
    }

    @Override
    public final void j(hea heaVar, int i) {
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (me1) heaVar;
        l3f.a(l3fVar, i);
    }

    @Override
    public final void k(hea heaVar, int i) {
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (me1) heaVar;
        l3f.a(l3fVar, i);
    }

    @Override
    public final void m(defpackage.hea r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mhe.m(hea, java.lang.String):void");
    }

    @Override
    public final void o(hea heaVar, String str) {
        l3f.j.b("onSessionStarted with sessionId = %s", str);
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (me1) heaVar;
        l3fVar.c();
        u7f u7fVar = l3fVar.g;
        u7fVar.f = str;
        l3fVar.a.a((gff) l3fVar.c.b(u7fVar).a(), 222);
        l3f.b(l3fVar);
        l3fVar.e();
    }

    @Override
    public final void onComplete(Task task) {
        me1.h((me1) ((bhd) this.b).c, "joinApplication", task);
    }

    public mhe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
