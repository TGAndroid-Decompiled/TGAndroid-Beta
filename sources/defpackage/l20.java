package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class l20 implements Runnable {
    public final byte a;
    public final p30 b;
    public final fc7 c;
    public final g16 d;

    public l20(p30 p30Var, g16 g16Var, fc7 fc7Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.d = g16Var;
        this.c = fc7Var;
    }

    @Override
    public final void run() {
        ArrayList t;
        TLRPC.TL_document tL_document;
        String a0;
        byte b = this.a;
        g16 g16Var = this.d;
        fc7 fc7Var = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                p30Var.H0(fc7Var, true, new k20(p30Var, g16Var, (byte) 4), false);
                return;
            case 1:
                long e = znc.h(p30Var.a).e();
                int i = znc.t0;
                int i2 = p30Var.a;
                if (i != i2) {
                    p30Var.v2.P0(i2);
                }
                if (fc7Var.i1() < 0) {
                    if (fc7Var.I0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) fc7Var.I0();
                        t = null;
                    }
                    g16Var.v();
                    xu2.u(null, 2131753895, new j41((FrameLayout) p30Var.b, p30Var.H0), 2131624189, 36);
                    return;
                }
                t = ho4.t(fc7Var);
                tL_document = null;
                int i3 = p30Var.a;
                if (t != null) {
                    pia.B(i3).p0(t, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    pia B = pia.B(i3);
                    nia e2 = nia.e(tL_document, null, fc7Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, p30Var.l2, false);
                    e = e;
                    B.q0(e2);
                }
                e R = LaunchActivity.R();
                if (R != null) {
                    j41 b0 = j41.b0(R);
                    if (e == znc.h(p30Var.a).e()) {
                        a0 = wi6.M0(2131750412, null);
                    } else if (e > 0) {
                        a0 = wi6.a0(null, null, 2131750411, qi3.s(e));
                    } else {
                        a0 = wi6.a0(null, null, 2131750416, qi3.s(e));
                    }
                    b0.Q(2131624029, 36, a0).j();
                }
                g16Var.v();
                xu2.u(null, 2131753895, new j41((FrameLayout) p30Var.b, p30Var.H0), 2131624189, 36);
                return;
            case 2:
                p30Var.G0(fc7Var);
                g16Var.v();
                return;
            case 3:
                g16Var.v();
                p30Var.C0(fc7Var);
                return;
            case 4:
                g16Var.v();
                p30Var.L0(fc7Var);
                return;
            case 5:
                p30Var.H0(fc7Var, false, new l20(p30Var, fc7Var, g16Var, (byte) 8), false);
                return;
            case 6:
                g16Var.v();
                p30Var.C0(fc7Var);
                return;
            case 7:
                g16Var.v();
                p30Var.L0(fc7Var);
                return;
            default:
                kk7 kk7Var = p30Var.l2;
                TLRPC.Document a = kk7Var.a();
                kk7Var.c.remove(fc7Var);
                if (kk7Var.a() != a) {
                    kk7Var.e();
                }
                p30Var.m2.remove(fc7Var);
                p30Var.p1.f();
                g16Var.v();
                p30Var.K0(false);
                xu2.u(null, 2131753897, new j41((FrameLayout) p30Var.b, p30Var.H0), 2131624054, 36);
                return;
        }
    }

    public l20(p30 p30Var, fc7 fc7Var, g16 g16Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = fc7Var;
        this.d = g16Var;
    }
}
