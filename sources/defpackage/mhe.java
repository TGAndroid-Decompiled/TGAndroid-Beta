package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class mhe implements cf9, pfa, OnCompleteListener {
    public final byte a;
    public final Object b;

    public mhe(jd4 jd4Var, String[] strArr) {
        this.a = (byte) 0;
        this.b = strArr;
    }

    @Override
    public final void a(iea ieaVar, int i) {
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (ne1) ieaVar;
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
                ((kt5) obj3).writeToParcel(obtain, 0);
                ((x9e) ((hbf) obj).k()).a(obtain, 1);
                return;
            default:
                ov5 ov5Var = new ov5((TaskCompletionSource) obj2, (byte) 1);
                vo voVar = new vo(new tr2(-1, -1, 0, true), false);
                voVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = zrd.a;
                obtain2.writeStrongBinder(ov5Var);
                zrd.b(obtain2, (GetCredentialRequest) obj3);
                zrd.b(obtain2, voVar);
                ((gn5) ((in5) ((xp5) obj).k())).a(obtain2, 1);
                return;
        }
    }

    @Override
    public final void b(iea ieaVar) {
        ki6 ki6Var = l3f.j;
        ki6Var.b("onSessionStarting", new Object[0]);
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (ne1) ieaVar;
        if (l3fVar.g != null) {
            Log.w(ki6Var.a, ki6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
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
    public final void c(iea ieaVar, int i) {
        l3f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (ne1) ieaVar;
        l3fVar.c();
        u2f.h(l3fVar.g);
        l3fVar.a.a(l3fVar.c.a(l3fVar.g, i), 225);
        l3f.b(l3fVar);
        l3fVar.e.removeCallbacks(l3fVar.d);
    }

    @Override
    public final void d(iea ieaVar) {
        ((l3f) this.b).h = (ne1) ieaVar;
    }

    @Override
    public final void f(iea ieaVar, boolean z) {
        l3f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (ne1) ieaVar;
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
    public final void j(iea ieaVar, int i) {
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (ne1) ieaVar;
        l3f.a(l3fVar, i);
    }

    @Override
    public final void k(iea ieaVar, int i) {
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (ne1) ieaVar;
        l3f.a(l3fVar, i);
    }

    @Override
    public final void m(defpackage.iea r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mhe.m(iea, java.lang.String):void");
    }

    @Override
    public final void o(iea ieaVar, String str) {
        l3f.j.b("onSessionStarted with sessionId = %s", str);
        l3f l3fVar = (l3f) this.b;
        l3fVar.h = (ne1) ieaVar;
        l3fVar.c();
        u7f u7fVar = l3fVar.g;
        u7fVar.f = str;
        l3fVar.a.a((gff) l3fVar.c.b(u7fVar).a(), 222);
        l3f.b(l3fVar);
        l3fVar.e();
    }

    @Override
    public final void onComplete(Task task) {
        ne1.h((ne1) ((bhd) this.b).c, "joinApplication", task);
    }

    public mhe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
