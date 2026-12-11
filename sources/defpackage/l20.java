package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class l20 implements Runnable {
    public final byte a;
    public final p30 b;
    public final ca7 c;
    public final uz5 d;

    public l20(p30 p30Var, uz5 uz5Var, ca7 ca7Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.d = uz5Var;
        this.c = ca7Var;
    }

    @Override
    public final void run() {
        ArrayList t;
        TLRPC.TL_document tL_document;
        String a0;
        byte b = this.a;
        uz5 uz5Var = this.d;
        ca7 ca7Var = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                p30Var.G0(ca7Var, true, new k20(p30Var, uz5Var, (byte) 4), false);
                return;
            case 1:
                long e = djc.h(p30Var.a).e();
                int i = djc.t0;
                int i2 = p30Var.a;
                if (i != i2) {
                    p30Var.v2.N0(i2);
                }
                if (ca7Var.f1() < 0) {
                    if (ca7Var.F0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) ca7Var.F0();
                        t = null;
                    }
                    uz5Var.v();
                    ku2.u(null, 2131753895, new m41((FrameLayout) p30Var.b, p30Var.H0), 2131624188, 36);
                    return;
                }
                t = ah4.t(ca7Var);
                tL_document = null;
                int i3 = p30Var.a;
                if (t != null) {
                    ifa.B(i3).p0(t, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    ifa B = ifa.B(i3);
                    gfa e2 = gfa.e(tL_document, null, ca7Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, p30Var.l2, false);
                    e = e;
                    B.q0(e2);
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    m41 b0 = m41.b0(Q);
                    if (e == djc.h(p30Var.a).e()) {
                        a0 = jh6.M0(2131750453, null);
                    } else if (e > 0) {
                        a0 = jh6.a0(null, null, 2131750452, fi3.s(e));
                    } else {
                        a0 = jh6.a0(null, null, 2131750457, fi3.s(e));
                    }
                    b0.Q(2131624029, 36, a0).j();
                }
                uz5Var.v();
                ku2.u(null, 2131753895, new m41((FrameLayout) p30Var.b, p30Var.H0), 2131624188, 36);
                return;
            case 2:
                p30Var.F0(ca7Var);
                uz5Var.v();
                return;
            case 3:
                uz5Var.v();
                p30Var.B0(ca7Var);
                return;
            case 4:
                uz5Var.v();
                p30Var.K0(ca7Var);
                return;
            case 5:
                p30Var.G0(ca7Var, false, new l20(p30Var, ca7Var, uz5Var, (byte) 8), false);
                return;
            case 6:
                uz5Var.v();
                p30Var.B0(ca7Var);
                return;
            case 7:
                uz5Var.v();
                p30Var.K0(ca7Var);
                return;
            default:
                gi7 gi7Var = p30Var.l2;
                TLRPC.Document a = gi7Var.a();
                gi7Var.c.remove(ca7Var);
                if (gi7Var.a() != a) {
                    gi7Var.e();
                }
                p30Var.m2.remove(ca7Var);
                p30Var.p1.f();
                uz5Var.v();
                p30Var.J0(false);
                ku2.u(null, 2131753897, new m41((FrameLayout) p30Var.b, p30Var.H0), 2131624053, 36);
                return;
        }
    }

    public l20(p30 p30Var, ca7 ca7Var, uz5 uz5Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = ca7Var;
        this.d = uz5Var;
    }
}
