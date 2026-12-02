package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class b20 implements Runnable {
    public final byte a;
    public final f30 b;
    public final t87 c;
    public final cy5 d;

    public b20(f30 f30Var, cy5 cy5Var, t87 t87Var, byte b) {
        this.a = b;
        this.b = f30Var;
        this.d = cy5Var;
        this.c = t87Var;
    }

    @Override
    public final void run() {
        ArrayList t;
        TLRPC.TL_document tL_document;
        String a0;
        byte b = this.a;
        cy5 cy5Var = this.d;
        t87 t87Var = this.c;
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                f30Var.G0(t87Var, true, new a20(f30Var, cy5Var, (byte) 4), false);
                return;
            case 1:
                long e = ygc.h(f30Var.a).e();
                int i = ygc.t0;
                int i2 = f30Var.a;
                if (i != i2) {
                    f30Var.v2.N0(i2);
                }
                if (t87Var.e1() < 0) {
                    if (t87Var.F0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) t87Var.F0();
                        t = null;
                    }
                    cy5Var.v();
                    wt2.v(null, 2131753894, new b41((FrameLayout) f30Var.b, f30Var.H0), 2131624187, 36);
                    return;
                }
                t = jg4.t(t87Var);
                tL_document = null;
                int i3 = f30Var.a;
                if (t != null) {
                    dda.B(i3).p0(t, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    dda B = dda.B(i3);
                    bda e2 = bda.e(tL_document, null, t87Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, f30Var.l2, false);
                    e = e;
                    B.q0(e2);
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    b41 b0 = b41.b0(Q);
                    if (e == ygc.h(f30Var.a).e()) {
                        a0 = pf6.M0(2131750451, null);
                    } else if (e > 0) {
                        a0 = pf6.a0(null, null, 2131750450, uh3.s(e));
                    } else {
                        a0 = pf6.a0(null, null, 2131750455, uh3.s(e));
                    }
                    b0.Q(2131624029, 36, a0).j();
                }
                cy5Var.v();
                wt2.v(null, 2131753894, new b41((FrameLayout) f30Var.b, f30Var.H0), 2131624187, 36);
                return;
            case 2:
                f30Var.F0(t87Var);
                cy5Var.v();
                return;
            case 3:
                cy5Var.v();
                f30Var.B0(t87Var);
                return;
            case 4:
                cy5Var.v();
                f30Var.K0(t87Var);
                return;
            case 5:
                f30Var.G0(t87Var, false, new b20(f30Var, t87Var, cy5Var, (byte) 8), false);
                return;
            case 6:
                cy5Var.v();
                f30Var.B0(t87Var);
                return;
            case 7:
                cy5Var.v();
                f30Var.K0(t87Var);
                return;
            default:
                ug7 ug7Var = f30Var.l2;
                TLRPC.Document a = ug7Var.a();
                ug7Var.c.remove(t87Var);
                if (ug7Var.a() != a) {
                    ug7Var.e();
                }
                f30Var.m2.remove(t87Var);
                f30Var.p1.f();
                cy5Var.v();
                f30Var.J0(false);
                wt2.v(null, 2131753896, new b41((FrameLayout) f30Var.b, f30Var.H0), 2131624052, 36);
                return;
        }
    }

    public b20(f30 f30Var, t87 t87Var, cy5 cy5Var, byte b) {
        this.a = b;
        this.b = f30Var;
        this.c = t87Var;
        this.d = cy5Var;
    }
}
