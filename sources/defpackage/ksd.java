package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CountDownLatch;
public final class ksd implements ie9, db6, OnCompleteListener, wea {
    public final byte a;
    public final Object b;

    public ksd(nc4 nc4Var, String[] strArr) {
        this.a = (byte) 3;
        this.b = strArr;
    }

    @Override
    public final void C(pda pdaVar) {
        ((k2f) this.b).h = (ae1) pdaVar;
    }

    @Override
    public final void E(pda pdaVar, boolean z) {
        k2f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        k2f k2fVar = (k2f) this.b;
        k2fVar.h = (ae1) pdaVar;
        k2fVar.c();
        t1f.h(k2fVar.g);
        bef b = k2fVar.c.b(k2fVar.g);
        qdf m = rdf.m(b.d());
        m.c();
        rdf.p((rdf) m.b, z);
        b.c();
        def.p((def) b.b, (rdf) m.a());
        k2fVar.a.a((def) b.a(), 227);
        k2f.b(k2fVar);
        k2fVar.e();
    }

    @Override
    public final void F(pda pdaVar, int i) {
        k2f k2fVar = (k2f) this.b;
        k2fVar.h = (ae1) pdaVar;
        k2f.a(k2fVar, i);
    }

    @Override
    public final void L(pda pdaVar, int i) {
        k2f k2fVar = (k2f) this.b;
        k2fVar.h = (ae1) pdaVar;
        k2f.a(k2fVar, i);
    }

    @Override
    public final void Q(defpackage.pda r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ksd.Q(pda, java.lang.String):void");
    }

    @Override
    public final void S(pda pdaVar, String str) {
        k2f.j.b("onSessionStarted with sessionId = %s", str);
        k2f k2fVar = (k2f) this.b;
        k2fVar.h = (ae1) pdaVar;
        k2fVar.c();
        s6f s6fVar = k2fVar.g;
        s6fVar.f = str;
        k2fVar.a.a((def) k2fVar.c.b(s6fVar).a(), 222);
        k2f.b(k2fVar);
        k2fVar.e();
    }

    @Override
    public final void a(Object obj) {
        cb6 cb6Var;
        g35 g35Var = (g35) obj;
        px pxVar = ((kwd) this.b).b;
        synchronized (pxVar) {
            pxVar.b = false;
            cb6Var = ((eb6) pxVar.c).b;
        }
        if (cb6Var != null) {
            ((nc4) pxVar.d).c(cb6Var, 2441);
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                edf edfVar = (edf) ((xxd) obj).k();
                oud oudVar = new oud((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = edfVar.R();
                int i = xqd.a;
                R.writeInt(1);
                ((tg6) obj3).writeToParcel(R, 0);
                xqd.c(R, oudVar);
                R.writeString(null);
                edfVar.V(R, 63);
                return;
            case 1:
            case 2:
            default:
                su5 su5Var = new su5((TaskCompletionSource) obj2, (byte) 1);
                ho hoVar = new ho(new fr2(-1, -1, 0, true), false);
                hoVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = wqd.a;
                obtain.writeStrongBinder(su5Var);
                wqd.b(obtain, (GetCredentialRequest) obj3);
                wqd.b(obtain, hoVar);
                ((km5) ((mm5) ((bp5) obj).k())).a(obtain, 1);
                return;
            case 3:
                i2f i2fVar = new i2f((TaskCompletionSource) obj2, (byte) 0);
                vhd vhdVar = (vhd) ((jff) obj).k();
                Parcel R2 = vhdVar.R();
                pqd.d(R2, i2fVar);
                R2.writeStringArray((String[]) obj3);
                vhdVar.W(R2, 5);
                return;
            case 4:
                ywe yweVar = new ywe((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i3 = erd.a;
                obtain2.writeStrongBinder(yweVar);
                obtain2.writeInt(1);
                ((os5) obj3).writeToParcel(obtain2, 0);
                ((v8e) ((eaf) obj).k()).a(obtain2, 1);
                return;
        }
    }

    @Override
    public final void o(pda pdaVar, int i) {
        k2f k2fVar = (k2f) this.b;
        k2fVar.h = (ae1) pdaVar;
        k2f.a(k2fVar, i);
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((CountDownLatch) obj).countDown();
                return;
            default:
                ae1.h((ae1) ((zfd) obj).c, "joinApplication", task);
                return;
        }
    }

    @Override
    public final void q(pda pdaVar) {
        oh6 oh6Var = k2f.j;
        oh6Var.b("onSessionStarting", new Object[0]);
        k2f k2fVar = (k2f) this.b;
        k2fVar.h = (ae1) pdaVar;
        if (k2fVar.g != null) {
            Log.w(oh6Var.a, oh6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        k2fVar.d();
        jaf jafVar = k2fVar.c;
        s6f s6fVar = k2fVar.g;
        bef b = jafVar.b(s6fVar);
        if (s6fVar.j == 1) {
            qdf m = rdf.m(b.d());
            m.c();
            rdf.r((rdf) m.b, 17);
            b.e((rdf) m.a());
        }
        k2fVar.a.a((def) b.a(), 221);
    }

    @Override
    public final void r(pda pdaVar, int i) {
        k2f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        k2f k2fVar = (k2f) this.b;
        k2fVar.h = (ae1) pdaVar;
        k2fVar.c();
        t1f.h(k2fVar.g);
        k2fVar.a.a(k2fVar.c.a(k2fVar.g, i), 225);
        k2f.b(k2fVar);
        k2fVar.e.removeCallbacks(k2fVar.d);
    }

    public ksd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
