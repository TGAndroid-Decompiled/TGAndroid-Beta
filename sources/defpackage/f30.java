package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class f30 implements Runnable {
    public final byte a;
    public final j40 b;
    public final dc7 c;
    public final h16 d;

    public f30(j40 j40Var, h16 h16Var, dc7 dc7Var, byte b) {
        this.a = b;
        this.b = j40Var;
        this.d = h16Var;
        this.c = dc7Var;
    }

    @Override
    public final void run() {
        ArrayList t;
        TLRPC.TL_document tL_document;
        String a0;
        byte b = this.a;
        h16 h16Var = this.d;
        dc7 dc7Var = this.c;
        j40 j40Var = this.b;
        switch (b) {
            case 0:
                j40Var.H0(dc7Var, true, new e30(j40Var, h16Var, (byte) 4), false);
                return;
            case 1:
                long e = t9f.h(j40Var.a).e();
                int i = t9f.w0;
                int i2 = j40Var.a;
                if (i != i2) {
                    j40Var.y2.P0(i2);
                }
                if (dc7Var.j1() < 0) {
                    if (dc7Var.I0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) dc7Var.I0();
                        t = null;
                    }
                    h16Var.v();
                    eu2.v(null, 2131753863, new v41((FrameLayout) j40Var.b, j40Var.K0), 2131624202, 36);
                    return;
                }
                t = zt6.t(dc7Var);
                tL_document = null;
                int i3 = j40Var.a;
                if (t != null) {
                    oha.B(i3).p0(t, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    oha B = oha.B(i3);
                    mha f = mha.f(tL_document, null, dc7Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, j40Var.o2, false);
                    e = e;
                    B.q0(f);
                }
                e R = LaunchActivity.R();
                if (R != null) {
                    v41 b0 = v41.b0(R);
                    if (e == t9f.h(j40Var.a).e()) {
                        a0 = fj6.M0(2131750378, null);
                    } else if (e > 0) {
                        a0 = fj6.a0(null, null, 2131750377, gj3.s(e));
                    } else {
                        a0 = fj6.a0(null, null, 2131750382, gj3.s(e));
                    }
                    b0.Q(2131624029, 36, a0).j();
                }
                h16Var.v();
                eu2.v(null, 2131753863, new v41((FrameLayout) j40Var.b, j40Var.K0), 2131624202, 36);
                return;
            case 2:
                j40Var.G0(dc7Var);
                h16Var.v();
                return;
            case 3:
                h16Var.v();
                j40Var.C0(dc7Var);
                return;
            case 4:
                h16Var.v();
                j40Var.L0(dc7Var);
                return;
            case 5:
                j40Var.H0(dc7Var, false, new f30(j40Var, dc7Var, h16Var, (byte) 8), false);
                return;
            case 6:
                h16Var.v();
                j40Var.C0(dc7Var);
                return;
            case 7:
                h16Var.v();
                j40Var.L0(dc7Var);
                return;
            default:
                hk7 hk7Var = j40Var.o2;
                TLRPC.Document a = hk7Var.a();
                hk7Var.c.remove(dc7Var);
                if (hk7Var.a() != a) {
                    hk7Var.e();
                }
                j40Var.p2.remove(dc7Var);
                j40Var.s1.f();
                h16Var.v();
                j40Var.K0(false);
                eu2.v(null, 2131753865, new v41((FrameLayout) j40Var.b, j40Var.K0), 2131624068, 36);
                return;
        }
    }

    public f30(j40 j40Var, dc7 dc7Var, h16 h16Var, byte b) {
        this.a = b;
        this.b = j40Var;
        this.c = dc7Var;
        this.d = h16Var;
    }
}
