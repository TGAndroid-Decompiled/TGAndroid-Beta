package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CountDownLatch;
public final class osd implements me9, db6, OnCompleteListener, afa {
    public final byte a;
    public final Object b;

    public osd(nc4 nc4Var, String[] strArr) {
        this.a = (byte) 3;
        this.b = strArr;
    }

    @Override
    public final void C(tda tdaVar) {
        ((o2f) this.b).h = (ae1) tdaVar;
    }

    @Override
    public final void E(tda tdaVar, boolean z) {
        o2f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        o2f o2fVar = (o2f) this.b;
        o2fVar.h = (ae1) tdaVar;
        o2fVar.c();
        x1f.h(o2fVar.g);
        fef b = o2fVar.c.b(o2fVar.g);
        udf m = vdf.m(b.d());
        m.c();
        vdf.p((vdf) m.b, z);
        b.c();
        hef.p((hef) b.b, (vdf) m.a());
        o2fVar.a.a((hef) b.a(), 227);
        o2f.b(o2fVar);
        o2fVar.e();
    }

    @Override
    public final void F(tda tdaVar, int i) {
        o2f o2fVar = (o2f) this.b;
        o2fVar.h = (ae1) tdaVar;
        o2f.a(o2fVar, i);
    }

    @Override
    public final void L(tda tdaVar, int i) {
        o2f o2fVar = (o2f) this.b;
        o2fVar.h = (ae1) tdaVar;
        o2f.a(o2fVar, i);
    }

    @Override
    public final void Q(defpackage.tda r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.osd.Q(tda, java.lang.String):void");
    }

    @Override
    public final void S(tda tdaVar, String str) {
        o2f.j.b("onSessionStarted with sessionId = %s", str);
        o2f o2fVar = (o2f) this.b;
        o2fVar.h = (ae1) tdaVar;
        o2fVar.c();
        w6f w6fVar = o2fVar.g;
        w6fVar.f = str;
        o2fVar.a.a((hef) o2fVar.c.b(w6fVar).a(), 222);
        o2f.b(o2fVar);
        o2fVar.e();
    }

    @Override
    public final void a(Object obj) {
        cb6 cb6Var;
        g35 g35Var = (g35) obj;
        px pxVar = ((owd) this.b).b;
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
                idf idfVar = (idf) ((byd) obj).k();
                sud sudVar = new sud((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = idfVar.R();
                int i = brd.a;
                R.writeInt(1);
                ((tg6) obj3).writeToParcel(R, 0);
                brd.c(R, sudVar);
                R.writeString(null);
                idfVar.V(R, 63);
                return;
            case 1:
            case 2:
            default:
                su5 su5Var = new su5((TaskCompletionSource) obj2, (byte) 1);
                ho hoVar = new ho(new fr2(-1, -1, 0, true), false);
                hoVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = ard.a;
                obtain.writeStrongBinder(su5Var);
                ard.b(obtain, (GetCredentialRequest) obj3);
                ard.b(obtain, hoVar);
                ((km5) ((mm5) ((bp5) obj).k())).a(obtain, 1);
                return;
            case 3:
                m2f m2fVar = new m2f((TaskCompletionSource) obj2, (byte) 0);
                zhd zhdVar = (zhd) ((nff) obj).k();
                Parcel R2 = zhdVar.R();
                tqd.d(R2, m2fVar);
                R2.writeStringArray((String[]) obj3);
                zhdVar.W(R2, 5);
                return;
            case 4:
                cxe cxeVar = new cxe((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i3 = ird.a;
                obtain2.writeStrongBinder(cxeVar);
                obtain2.writeInt(1);
                ((os5) obj3).writeToParcel(obtain2, 0);
                ((z8e) ((iaf) obj).k()).a(obtain2, 1);
                return;
        }
    }

    @Override
    public final void o(tda tdaVar, int i) {
        o2f o2fVar = (o2f) this.b;
        o2fVar.h = (ae1) tdaVar;
        o2f.a(o2fVar, i);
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
                ae1.h((ae1) ((dgd) obj).c, "joinApplication", task);
                return;
        }
    }

    @Override
    public final void q(tda tdaVar) {
        oh6 oh6Var = o2f.j;
        oh6Var.b("onSessionStarting", new Object[0]);
        o2f o2fVar = (o2f) this.b;
        o2fVar.h = (ae1) tdaVar;
        if (o2fVar.g != null) {
            Log.w(oh6Var.a, oh6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        o2fVar.d();
        naf nafVar = o2fVar.c;
        w6f w6fVar = o2fVar.g;
        fef b = nafVar.b(w6fVar);
        if (w6fVar.j == 1) {
            udf m = vdf.m(b.d());
            m.c();
            vdf.r((vdf) m.b, 17);
            b.e((vdf) m.a());
        }
        o2fVar.a.a((hef) b.a(), 221);
    }

    @Override
    public final void r(tda tdaVar, int i) {
        o2f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        o2f o2fVar = (o2f) this.b;
        o2fVar.h = (ae1) tdaVar;
        o2fVar.c();
        x1f.h(o2fVar.g);
        o2fVar.a.a(o2fVar.c.a(o2fVar.g, i), 225);
        o2f.b(o2fVar);
        o2fVar.e.removeCallbacks(o2fVar.d);
    }

    public osd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
