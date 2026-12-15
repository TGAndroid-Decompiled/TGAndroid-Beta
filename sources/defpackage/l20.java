package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class l20 implements Runnable {
    public final byte a;
    public final p30 b;
    public final ab7 c;
    public final s06 d;

    public l20(p30 p30Var, s06 s06Var, ab7 ab7Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.d = s06Var;
        this.c = ab7Var;
    }

    @Override
    public final void run() {
        ArrayList t;
        TLRPC.TL_document tL_document;
        String a0;
        byte b = this.a;
        s06 s06Var = this.d;
        ab7 ab7Var = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                p30Var.G0(ab7Var, true, new k20(p30Var, s06Var, (byte) 4), false);
                return;
            case 1:
                long e = dlc.h(p30Var.a).e();
                int i = dlc.t0;
                int i2 = p30Var.a;
                if (i != i2) {
                    p30Var.v2.N0(i2);
                }
                if (ab7Var.f1() < 0) {
                    if (ab7Var.F0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) ab7Var.F0();
                        t = null;
                    }
                    s06Var.v();
                    zu2.u(null, 2131753895, new m41((FrameLayout) p30Var.b, p30Var.H0), 2131624188, 36);
                    return;
                }
                t = io4.t(ab7Var);
                tL_document = null;
                int i3 = p30Var.a;
                if (t != null) {
                    qga.B(i3).p0(t, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    qga B = qga.B(i3);
                    oga e2 = oga.e(tL_document, null, ab7Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, p30Var.l2, false);
                    e = e;
                    B.q0(e2);
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    m41 b0 = m41.b0(Q);
                    if (e == dlc.h(p30Var.a).e()) {
                        a0 = hi6.M0(2131750449, null);
                    } else if (e > 0) {
                        a0 = hi6.a0(null, null, 2131750448, si3.s(e));
                    } else {
                        a0 = hi6.a0(null, null, 2131750453, si3.s(e));
                    }
                    b0.Q(2131624029, 36, a0).j();
                }
                s06Var.v();
                zu2.u(null, 2131753895, new m41((FrameLayout) p30Var.b, p30Var.H0), 2131624188, 36);
                return;
            case 2:
                p30Var.F0(ab7Var);
                s06Var.v();
                return;
            case 3:
                s06Var.v();
                p30Var.B0(ab7Var);
                return;
            case 4:
                s06Var.v();
                p30Var.K0(ab7Var);
                return;
            case 5:
                p30Var.G0(ab7Var, false, new l20(p30Var, ab7Var, s06Var, (byte) 8), false);
                return;
            case 6:
                s06Var.v();
                p30Var.B0(ab7Var);
                return;
            case 7:
                s06Var.v();
                p30Var.K0(ab7Var);
                return;
            default:
                gj7 gj7Var = p30Var.l2;
                TLRPC.Document a = gj7Var.a();
                gj7Var.c.remove(ab7Var);
                if (gj7Var.a() != a) {
                    gj7Var.e();
                }
                p30Var.m2.remove(ab7Var);
                p30Var.p1.f();
                s06Var.v();
                p30Var.J0(false);
                zu2.u(null, 2131753897, new m41((FrameLayout) p30Var.b, p30Var.H0), 2131624053, 36);
                return;
        }
    }

    public l20(p30 p30Var, ab7 ab7Var, s06 s06Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = ab7Var;
        this.d = s06Var;
    }
}
