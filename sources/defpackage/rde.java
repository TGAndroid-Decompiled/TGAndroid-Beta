package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class rde implements ac9, pca, OnCompleteListener {
    public final byte a;
    public final Object b;

    public rde(mb4 mb4Var, String[] strArr) {
        this.a = (byte) 0;
        this.b = strArr;
    }

    @Override
    public final void B(iba ibaVar) {
        ((sze) this.b).h = (od1) ibaVar;
    }

    @Override
    public final void C(iba ibaVar, boolean z) {
        sze.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        sze szeVar = (sze) this.b;
        szeVar.h = (od1) ibaVar;
        szeVar.c();
        vye.h(szeVar.g);
        kbf b = szeVar.c.b(szeVar.g);
        yaf m = zaf.m(b.d());
        m.c();
        zaf.p((zaf) m.b, z);
        b.c();
        mbf.p((mbf) b.b, (zaf) m.a());
        szeVar.a.a((mbf) b.a(), 227);
        sze.b(szeVar);
        szeVar.e();
    }

    @Override
    public final void D(iba ibaVar, int i) {
        sze szeVar = (sze) this.b;
        szeVar.h = (od1) ibaVar;
        sze.a(szeVar, i);
    }

    @Override
    public final void J(iba ibaVar, int i) {
        sze szeVar = (sze) this.b;
        szeVar.h = (od1) ibaVar;
        sze.a(szeVar, i);
    }

    @Override
    public final void N(defpackage.iba r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rde.N(iba, java.lang.String):void");
    }

    @Override
    public final void P(iba ibaVar, String str) {
        sze.j.b("onSessionStarted with sessionId = %s", str);
        sze szeVar = (sze) this.b;
        szeVar.h = (od1) ibaVar;
        szeVar.c();
        b4f b4fVar = szeVar.g;
        b4fVar.f = str;
        szeVar.a.a((mbf) szeVar.c.b(b4fVar).a(), 222);
        sze.b(szeVar);
        szeVar.e();
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                qze qzeVar = new qze((TaskCompletionSource) obj2, (byte) 0);
                dfd dfdVar = (dfd) ((scf) obj).k();
                Parcel R = dfdVar.R();
                xnd.d(R, qzeVar);
                R.writeStringArray((String[]) obj3);
                dfdVar.W(R, 5);
                return;
            case 1:
                gue gueVar = new gue((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i = mod.a;
                obtain.writeStrongBinder(gueVar);
                obtain.writeInt(1);
                ((oq5) obj3).writeToParcel(obtain, 0);
                ((c6e) ((n7f) obj).k()).a(obtain, 1);
                return;
            default:
                ss5 ss5Var = new ss5((TaskCompletionSource) obj2, (byte) 1);
                ho hoVar = new ho(new lq2(-1, -1, 0, true), false);
                hoVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = eod.a;
                obtain2.writeStrongBinder(ss5Var);
                eod.b(obtain2, (GetCredentialRequest) obj3);
                eod.b(obtain2, hoVar);
                ((jk5) ((lk5) ((bn5) obj).k())).a(obtain2, 1);
                return;
        }
    }

    @Override
    public final void m(iba ibaVar, int i) {
        sze szeVar = (sze) this.b;
        szeVar.h = (od1) ibaVar;
        sze.a(szeVar, i);
    }

    @Override
    public final void n(iba ibaVar) {
        mf6 mf6Var = sze.j;
        mf6Var.b("onSessionStarting", new Object[0]);
        sze szeVar = (sze) this.b;
        szeVar.h = (od1) ibaVar;
        if (szeVar.g != null) {
            Log.w(mf6Var.a, mf6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        szeVar.d();
        s7f s7fVar = szeVar.c;
        b4f b4fVar = szeVar.g;
        kbf b = s7fVar.b(b4fVar);
        if (b4fVar.j == 1) {
            yaf m = zaf.m(b.d());
            m.c();
            zaf.r((zaf) m.b, 17);
            b.e((zaf) m.a());
        }
        szeVar.a.a((mbf) b.a(), 221);
    }

    @Override
    public final void onComplete(Task task) {
        od1.h((od1) ((hdd) this.b).c, "joinApplication", task);
    }

    @Override
    public final void p(iba ibaVar, int i) {
        sze.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        sze szeVar = (sze) this.b;
        szeVar.h = (od1) ibaVar;
        szeVar.c();
        vye.h(szeVar.g);
        szeVar.a.a(szeVar.c.a(szeVar.g, i), 225);
        sze.b(szeVar);
        szeVar.e.removeCallbacks(szeVar.d);
    }

    public rde(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
