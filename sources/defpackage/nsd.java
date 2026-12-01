package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CountDownLatch;
public final class nsd implements le9, db6, OnCompleteListener, zea {
    public final byte a;
    public final Object b;

    public nsd(oc4 oc4Var, String[] strArr) {
        this.a = (byte) 3;
        this.b = strArr;
    }

    @Override
    public final void C(sda sdaVar) {
        ((n2f) this.b).h = (ae1) sdaVar;
    }

    @Override
    public final void E(sda sdaVar, boolean z) {
        n2f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        n2f n2fVar = (n2f) this.b;
        n2fVar.h = (ae1) sdaVar;
        n2fVar.c();
        w1f.h(n2fVar.g);
        eef b = n2fVar.c.b(n2fVar.g);
        tdf m = udf.m(b.d());
        m.c();
        udf.p((udf) m.b, z);
        b.c();
        gef.p((gef) b.b, (udf) m.a());
        n2fVar.a.a((gef) b.a(), 227);
        n2f.b(n2fVar);
        n2fVar.e();
    }

    @Override
    public final void F(sda sdaVar, int i) {
        n2f n2fVar = (n2f) this.b;
        n2fVar.h = (ae1) sdaVar;
        n2f.a(n2fVar, i);
    }

    @Override
    public final void L(sda sdaVar, int i) {
        n2f n2fVar = (n2f) this.b;
        n2fVar.h = (ae1) sdaVar;
        n2f.a(n2fVar, i);
    }

    @Override
    public final void Q(defpackage.sda r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsd.Q(sda, java.lang.String):void");
    }

    @Override
    public final void S(sda sdaVar, String str) {
        n2f.j.b("onSessionStarted with sessionId = %s", str);
        n2f n2fVar = (n2f) this.b;
        n2fVar.h = (ae1) sdaVar;
        n2fVar.c();
        v6f v6fVar = n2fVar.g;
        v6fVar.f = str;
        n2fVar.a.a((gef) n2fVar.c.b(v6fVar).a(), 222);
        n2f.b(n2fVar);
        n2fVar.e();
    }

    @Override
    public final void a(Object obj) {
        cb6 cb6Var;
        h35 h35Var = (h35) obj;
        px pxVar = ((nwd) this.b).b;
        synchronized (pxVar) {
            pxVar.b = false;
            cb6Var = ((eb6) pxVar.c).b;
        }
        if (cb6Var != null) {
            ((oc4) pxVar.d).c(cb6Var, 2441);
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                hdf hdfVar = (hdf) ((ayd) obj).k();
                rud rudVar = new rud((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = hdfVar.R();
                int i = ard.a;
                R.writeInt(1);
                ((ug6) obj3).writeToParcel(R, 0);
                ard.c(R, rudVar);
                R.writeString(null);
                hdfVar.V(R, 63);
                return;
            case 1:
            case 2:
            default:
                tu5 tu5Var = new tu5((TaskCompletionSource) obj2, (byte) 1);
                ho hoVar = new ho(new fr2(-1, -1, 0, true), false);
                hoVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = zqd.a;
                obtain.writeStrongBinder(tu5Var);
                zqd.b(obtain, (GetCredentialRequest) obj3);
                zqd.b(obtain, hoVar);
                ((lm5) ((nm5) ((cp5) obj).k())).a(obtain, 1);
                return;
            case 3:
                l2f l2fVar = new l2f((TaskCompletionSource) obj2, (byte) 0);
                yhd yhdVar = (yhd) ((mff) obj).k();
                Parcel R2 = yhdVar.R();
                sqd.d(R2, l2fVar);
                R2.writeStringArray((String[]) obj3);
                yhdVar.W(R2, 5);
                return;
            case 4:
                bxe bxeVar = new bxe((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i3 = hrd.a;
                obtain2.writeStrongBinder(bxeVar);
                obtain2.writeInt(1);
                ((ps5) obj3).writeToParcel(obtain2, 0);
                ((y8e) ((haf) obj).k()).a(obtain2, 1);
                return;
        }
    }

    @Override
    public final void o(sda sdaVar, int i) {
        n2f n2fVar = (n2f) this.b;
        n2fVar.h = (ae1) sdaVar;
        n2f.a(n2fVar, i);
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
                ae1.h((ae1) ((cgd) obj).c, "joinApplication", task);
                return;
        }
    }

    @Override
    public final void q(sda sdaVar) {
        ph6 ph6Var = n2f.j;
        ph6Var.b("onSessionStarting", new Object[0]);
        n2f n2fVar = (n2f) this.b;
        n2fVar.h = (ae1) sdaVar;
        if (n2fVar.g != null) {
            Log.w(ph6Var.a, ph6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        n2fVar.d();
        maf mafVar = n2fVar.c;
        v6f v6fVar = n2fVar.g;
        eef b = mafVar.b(v6fVar);
        if (v6fVar.j == 1) {
            tdf m = udf.m(b.d());
            m.c();
            udf.r((udf) m.b, 17);
            b.e((udf) m.a());
        }
        n2fVar.a.a((gef) b.a(), 221);
    }

    @Override
    public final void r(sda sdaVar, int i) {
        n2f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        n2f n2fVar = (n2f) this.b;
        n2fVar.h = (ae1) sdaVar;
        n2fVar.c();
        w1f.h(n2fVar.g);
        n2fVar.a.a(n2fVar.c.a(n2fVar.g, i), 225);
        n2f.b(n2fVar);
        n2fVar.e.removeCallbacks(n2fVar.d);
    }

    public nsd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
