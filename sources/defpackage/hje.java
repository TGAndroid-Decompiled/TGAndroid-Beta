package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class hje implements rg9, hha, OnCompleteListener {
    public final byte a;
    public final Object b;

    public hje(wd4 wd4Var, String[] strArr) {
        this.a = (byte) 0;
        this.b = strArr;
    }

    @Override
    public final void a(aga agaVar, int i) {
        g5f g5fVar = (g5f) this.b;
        g5fVar.h = (se1) agaVar;
        g5f.a(g5fVar, i);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                e5f e5fVar = new e5f((TaskCompletionSource) obj2, (byte) 0);
                skd skdVar = (skd) ((hif) obj).k();
                Parcel R = skdVar.R();
                ntd.d(R, e5fVar);
                R.writeStringArray((String[]) obj3);
                skdVar.W(R, 5);
                return;
            case 1:
                uze uzeVar = new uze((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i = cud.a;
                obtain.writeStrongBinder(uzeVar);
                obtain.writeInt(1);
                ((yt5) obj3).writeToParcel(obtain, 0);
                ((sbe) ((cdf) obj).k()).a(obtain, 1);
                return;
            default:
                bw5 bw5Var = new bw5((TaskCompletionSource) obj2, (byte) 1);
                ap apVar = new ap(new xr2(-1, -1, 0, true), false);
                apVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = utd.a;
                obtain2.writeStrongBinder(bw5Var);
                utd.b(obtain2, (GetCredentialRequest) obj3);
                utd.b(obtain2, apVar);
                ((tn5) ((vn5) ((lq5) obj).k())).a(obtain2, 1);
                return;
        }
    }

    @Override
    public final void b(aga agaVar) {
        zi6 zi6Var = g5f.j;
        zi6Var.b("onSessionStarting", new Object[0]);
        g5f g5fVar = (g5f) this.b;
        g5fVar.h = (se1) agaVar;
        if (g5fVar.g != null) {
            Log.w(zi6Var.a, zi6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        g5fVar.d();
        hdf hdfVar = g5fVar.c;
        p9f p9fVar = g5fVar.g;
        ahf b = hdfVar.b(p9fVar);
        if (p9fVar.j == 1) {
            ogf m = pgf.m(b.d());
            m.c();
            pgf.r((pgf) m.b, 17);
            b.e((pgf) m.a());
        }
        g5fVar.a.a((chf) b.a(), 221);
    }

    @Override
    public final void d(aga agaVar, int i) {
        g5f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        g5f g5fVar = (g5f) this.b;
        g5fVar.h = (se1) agaVar;
        g5fVar.c();
        r4f.h(g5fVar.g);
        g5fVar.a.a(g5fVar.c.a(g5fVar.g, i), 225);
        g5f.b(g5fVar);
        g5fVar.e.removeCallbacks(g5fVar.d);
    }

    @Override
    public final void e(aga agaVar) {
        ((g5f) this.b).h = (se1) agaVar;
    }

    @Override
    public final void f(aga agaVar, boolean z) {
        g5f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        g5f g5fVar = (g5f) this.b;
        g5fVar.h = (se1) agaVar;
        g5fVar.c();
        r4f.h(g5fVar.g);
        ahf b = g5fVar.c.b(g5fVar.g);
        ogf m = pgf.m(b.d());
        m.c();
        pgf.p((pgf) m.b, z);
        b.c();
        chf.p((chf) b.b, (pgf) m.a());
        g5fVar.a.a((chf) b.a(), 227);
        g5f.b(g5fVar);
        g5fVar.e();
    }

    @Override
    public final void g(aga agaVar, int i) {
        g5f g5fVar = (g5f) this.b;
        g5fVar.h = (se1) agaVar;
        g5f.a(g5fVar, i);
    }

    @Override
    public final void k(aga agaVar, int i) {
        g5f g5fVar = (g5f) this.b;
        g5fVar.h = (se1) agaVar;
        g5f.a(g5fVar, i);
    }

    @Override
    public final void l(defpackage.aga r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hje.l(aga, java.lang.String):void");
    }

    @Override
    public final void m(aga agaVar, String str) {
        g5f.j.b("onSessionStarted with sessionId = %s", str);
        g5f g5fVar = (g5f) this.b;
        g5fVar.h = (se1) agaVar;
        g5fVar.c();
        p9f p9fVar = g5fVar.g;
        p9fVar.f = str;
        g5fVar.a.a((chf) g5fVar.c.b(p9fVar).a(), 222);
        g5f.b(g5fVar);
        g5fVar.e();
    }

    @Override
    public final void onComplete(Task task) {
        se1.h((se1) ((wid) this.b).c, "joinApplication", task);
    }

    public hje(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
