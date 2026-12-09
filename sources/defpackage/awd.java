package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CountDownLatch;
public final class awd implements vh9, sd6, OnCompleteListener, cia {
    public final byte a;
    public final Object b;

    public awd(ae4 ae4Var, String[] strArr) {
        this.a = (byte) 3;
        this.b = strArr;
    }

    @Override
    public final void B(vga vgaVar) {
        ((a6f) this.b).h = (xe1) vgaVar;
    }

    @Override
    public final void C(vga vgaVar, boolean z) {
        a6f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        a6f a6fVar = (a6f) this.b;
        a6fVar.h = (xe1) vgaVar;
        a6fVar.c();
        o5f.h(a6fVar.g);
        thf b = a6fVar.c.b(a6fVar.g);
        hhf m = ihf.m(b.d());
        m.c();
        ihf.p((ihf) m.b, z);
        b.c();
        vhf.p((vhf) b.b, (ihf) m.a());
        a6fVar.a.a((vhf) b.a(), 227);
        a6f.b(a6fVar);
        a6fVar.e();
    }

    @Override
    public final void D(vga vgaVar, int i) {
        a6f a6fVar = (a6f) this.b;
        a6fVar.h = (xe1) vgaVar;
        a6f.a(a6fVar, i);
    }

    @Override
    public final void K(vga vgaVar, int i) {
        a6f a6fVar = (a6f) this.b;
        a6fVar.h = (xe1) vgaVar;
        a6f.a(a6fVar, i);
    }

    @Override
    public final void O(defpackage.vga r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.awd.O(vga, java.lang.String):void");
    }

    @Override
    public final void P(vga vgaVar, String str) {
        a6f.j.b("onSessionStarted with sessionId = %s", str);
        a6f a6fVar = (a6f) this.b;
        a6fVar.h = (xe1) vgaVar;
        a6fVar.c();
        jaf jafVar = a6fVar.g;
        jafVar.f = str;
        a6fVar.a.a((vhf) a6fVar.c.b(jafVar).a(), 222);
        a6f.b(a6fVar);
        a6fVar.e();
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                vgf vgfVar = (vgf) ((n1e) obj).k();
                eyd eydVar = new eyd((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = vgfVar.R();
                int i = nud.a;
                R.writeInt(1);
                ((jj6) obj3).writeToParcel(R, 0);
                nud.c(R, eydVar);
                R.writeString(null);
                vgfVar.V(R, 63);
                return;
            case 1:
            case 2:
            default:
                fx5 fx5Var = new fx5((TaskCompletionSource) obj2, (byte) 1);
                hp hpVar = new hp(new cs2(-1, -1, 0, true), false);
                hpVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = mud.a;
                obtain.writeStrongBinder(fx5Var);
                mud.b(obtain, (GetCredentialRequest) obj3);
                mud.b(obtain, hpVar);
                ((xo5) ((zo5) ((pr5) obj).k())).a(obtain, 1);
                return;
            case 3:
                y5f y5fVar = new y5f((TaskCompletionSource) obj2, (byte) 0);
                lld lldVar = (lld) ((ajf) obj).k();
                Parcel R2 = lldVar.R();
                fud.d(R2, y5fVar);
                R2.writeStringArray((String[]) obj3);
                lldVar.W(R2, 5);
                return;
            case 4:
                o0f o0fVar = new o0f((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i3 = uud.a;
                obtain2.writeStrongBinder(o0fVar);
                obtain2.writeInt(1);
                ((cv5) obj3).writeToParcel(obtain2, 0);
                ((lce) ((vdf) obj).k()).a(obtain2, 1);
                return;
        }
    }

    @Override
    public final void c(Object obj) {
        rd6 rd6Var;
        u55 u55Var = (u55) obj;
        oy oyVar = ((a0e) this.b).b;
        synchronized (oyVar) {
            oyVar.b = false;
            rd6Var = ((td6) oyVar.c).b;
        }
        if (rd6Var != null) {
            ((ae4) oyVar.d).c(rd6Var, 2441);
        }
    }

    @Override
    public final void l(vga vgaVar, int i) {
        a6f a6fVar = (a6f) this.b;
        a6fVar.h = (xe1) vgaVar;
        a6f.a(a6fVar, i);
    }

    @Override
    public final void m(vga vgaVar) {
        ek6 ek6Var = a6f.j;
        ek6Var.b("onSessionStarting", new Object[0]);
        a6f a6fVar = (a6f) this.b;
        a6fVar.h = (xe1) vgaVar;
        if (a6fVar.g != null) {
            Log.w(ek6Var.a, ek6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        a6fVar.d();
        aef aefVar = a6fVar.c;
        jaf jafVar = a6fVar.g;
        thf b = aefVar.b(jafVar);
        if (jafVar.j == 1) {
            hhf m = ihf.m(b.d());
            m.c();
            ihf.r((ihf) m.b, 17);
            b.e((ihf) m.a());
        }
        a6fVar.a.a((vhf) b.a(), 221);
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
                xe1.h((xe1) ((pjd) obj).c, "joinApplication", task);
                return;
        }
    }

    @Override
    public final void p(vga vgaVar, int i) {
        a6f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        a6f a6fVar = (a6f) this.b;
        a6fVar.h = (xe1) vgaVar;
        a6fVar.c();
        o5f.h(a6fVar.g);
        a6fVar.a.a(a6fVar.c.a(a6fVar.g, i), 225);
        a6f.b(a6fVar);
        a6fVar.e.removeCallbacks(a6fVar.d);
    }

    public awd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
