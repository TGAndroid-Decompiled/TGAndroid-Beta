package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class f30 implements Runnable {
    public final byte a;
    public final j40 b;
    public final xa7 c;
    public final g16 d;

    public f30(j40 j40Var, g16 g16Var, xa7 xa7Var, byte b) {
        this.a = b;
        this.b = j40Var;
        this.d = g16Var;
        this.c = xa7Var;
    }

    @Override
    public final void run() {
        ArrayList t;
        TLRPC.TL_document tL_document;
        String a0;
        byte b = this.a;
        g16 g16Var = this.d;
        xa7 xa7Var = this.c;
        j40 j40Var = this.b;
        switch (b) {
            case 0:
                j40Var.H0(xa7Var, true, new e30(j40Var, g16Var, (byte) 4), false);
                return;
            case 1:
                long e = b6f.h(j40Var.a).e();
                int i = b6f.w0;
                int i2 = j40Var.a;
                if (i != i2) {
                    j40Var.y2.P0(i2);
                }
                if (xa7Var.j1() < 0) {
                    if (xa7Var.I0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) xa7Var.I0();
                        t = null;
                    }
                    g16Var.v();
                    du2.v(null, 2131753863, new u41((FrameLayout) j40Var.b, j40Var.K0), 2131624202, 36);
                    return;
                }
                t = ss6.t(xa7Var);
                tL_document = null;
                int i3 = j40Var.a;
                if (t != null) {
                    vfa.B(i3).p0(t, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    vfa B = vfa.B(i3);
                    tfa f = tfa.f(tL_document, null, xa7Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, j40Var.o2, false);
                    e = e;
                    B.q0(f);
                }
                e R = LaunchActivity.R();
                if (R != null) {
                    u41 b0 = u41.b0(R);
                    if (e == b6f.h(j40Var.a).e()) {
                        a0 = ki6.M0(2131750378, null);
                    } else if (e > 0) {
                        a0 = ki6.a0(null, null, 2131750377, fj3.s(e));
                    } else {
                        a0 = ki6.a0(null, null, 2131750382, fj3.s(e));
                    }
                    b0.Q(2131624029, 36, a0).j();
                }
                g16Var.v();
                du2.v(null, 2131753863, new u41((FrameLayout) j40Var.b, j40Var.K0), 2131624202, 36);
                return;
            case 2:
                j40Var.G0(xa7Var);
                g16Var.v();
                return;
            case 3:
                g16Var.v();
                j40Var.C0(xa7Var);
                return;
            case 4:
                g16Var.v();
                j40Var.L0(xa7Var);
                return;
            case 5:
                j40Var.H0(xa7Var, false, new f30(j40Var, xa7Var, g16Var, (byte) 8), false);
                return;
            case 6:
                g16Var.v();
                j40Var.C0(xa7Var);
                return;
            case 7:
                g16Var.v();
                j40Var.L0(xa7Var);
                return;
            default:
                bj7 bj7Var = j40Var.o2;
                TLRPC.Document a = bj7Var.a();
                bj7Var.c.remove(xa7Var);
                if (bj7Var.a() != a) {
                    bj7Var.e();
                }
                j40Var.p2.remove(xa7Var);
                j40Var.s1.f();
                g16Var.v();
                j40Var.K0(false);
                du2.v(null, 2131753865, new u41((FrameLayout) j40Var.b, j40Var.K0), 2131624068, 36);
                return;
        }
    }

    public f30(j40 j40Var, xa7 xa7Var, g16 g16Var, byte b) {
        this.a = b;
        this.b = j40Var;
        this.c = xa7Var;
        this.d = g16Var;
    }
}
