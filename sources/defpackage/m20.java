package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class m20 implements Runnable {
    public final byte a;
    public final q30 b;
    public final pa7 c;
    public final wz5 d;

    public m20(q30 q30Var, wz5 wz5Var, pa7 pa7Var, byte b) {
        this.a = b;
        this.b = q30Var;
        this.d = wz5Var;
        this.c = pa7Var;
    }

    @Override
    public final void run() {
        ArrayList t;
        TLRPC.TL_document tL_document;
        String a0;
        byte b = this.a;
        wz5 wz5Var = this.d;
        pa7 pa7Var = this.c;
        q30 q30Var = this.b;
        switch (b) {
            case 0:
                q30Var.G0(pa7Var, true, new l20(q30Var, wz5Var, (byte) 4), false);
                return;
            case 1:
                long e = njc.h(q30Var.a).e();
                int i = njc.t0;
                int i2 = q30Var.a;
                if (i != i2) {
                    q30Var.v2.N0(i2);
                }
                if (pa7Var.f1() < 0) {
                    if (pa7Var.F0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) pa7Var.F0();
                        t = null;
                    }
                    wz5Var.v();
                    lu2.u(null, 2131753894, new m41((FrameLayout) q30Var.b, q30Var.H0), 2131624188, 36);
                    return;
                }
                t = bh4.t(pa7Var);
                tL_document = null;
                int i3 = q30Var.a;
                if (t != null) {
                    qfa.B(i3).p0(t, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    qfa B = qfa.B(i3);
                    ofa e2 = ofa.e(tL_document, null, pa7Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, q30Var.l2, false);
                    e = e;
                    B.q0(e2);
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    m41 b0 = m41.b0(Q);
                    if (e == njc.h(q30Var.a).e()) {
                        a0 = kh6.M0(2131750452, null);
                    } else if (e > 0) {
                        a0 = kh6.a0(null, null, 2131750451, gi3.s(e));
                    } else {
                        a0 = kh6.a0(null, null, 2131750456, gi3.s(e));
                    }
                    b0.Q(2131624029, 36, a0).j();
                }
                wz5Var.v();
                lu2.u(null, 2131753894, new m41((FrameLayout) q30Var.b, q30Var.H0), 2131624188, 36);
                return;
            case 2:
                q30Var.F0(pa7Var);
                wz5Var.v();
                return;
            case 3:
                wz5Var.v();
                q30Var.B0(pa7Var);
                return;
            case 4:
                wz5Var.v();
                q30Var.K0(pa7Var);
                return;
            case 5:
                q30Var.G0(pa7Var, false, new m20(q30Var, pa7Var, wz5Var, (byte) 8), false);
                return;
            case 6:
                wz5Var.v();
                q30Var.B0(pa7Var);
                return;
            case 7:
                wz5Var.v();
                q30Var.K0(pa7Var);
                return;
            default:
                si7 si7Var = q30Var.l2;
                TLRPC.Document a = si7Var.a();
                si7Var.c.remove(pa7Var);
                if (si7Var.a() != a) {
                    si7Var.e();
                }
                q30Var.m2.remove(pa7Var);
                q30Var.p1.f();
                wz5Var.v();
                q30Var.J0(false);
                lu2.u(null, 2131753896, new m41((FrameLayout) q30Var.b, q30Var.H0), 2131624053, 36);
                return;
        }
    }

    public m20(q30 q30Var, pa7 pa7Var, wz5 wz5Var, byte b) {
        this.a = b;
        this.b = q30Var;
        this.c = pa7Var;
        this.d = wz5Var;
    }
}
