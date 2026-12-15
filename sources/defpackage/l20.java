package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class l20 implements Runnable {
    public final byte a;
    public final p30 b;
    public final xa7 c;
    public final q06 d;

    public l20(p30 p30Var, q06 q06Var, xa7 xa7Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.d = q06Var;
        this.c = xa7Var;
    }

    @Override
    public final void run() {
        ArrayList t;
        TLRPC.TL_document tL_document;
        String a0;
        byte b = this.a;
        q06 q06Var = this.d;
        xa7 xa7Var = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                p30Var.G0(xa7Var, true, new k20(p30Var, q06Var, (byte) 4), false);
                return;
            case 1:
                long e = wkc.h(p30Var.a).e();
                int i = wkc.t0;
                int i2 = p30Var.a;
                if (i != i2) {
                    p30Var.v2.N0(i2);
                }
                if (xa7Var.f1() < 0) {
                    if (xa7Var.F0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) xa7Var.F0();
                        t = null;
                    }
                    q06Var.v();
                    zu2.u(null, 2131753895, new m41((FrameLayout) p30Var.b, p30Var.H0), 2131624188, 36);
                    return;
                }
                t = go4.t(xa7Var);
                tL_document = null;
                int i3 = p30Var.a;
                if (t != null) {
                    nga.B(i3).p0(t, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    nga B = nga.B(i3);
                    lga e2 = lga.e(tL_document, null, xa7Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, p30Var.l2, false);
                    e = e;
                    B.q0(e2);
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    m41 b0 = m41.b0(Q);
                    if (e == wkc.h(p30Var.a).e()) {
                        a0 = fi6.M0(2131750449, null);
                    } else if (e > 0) {
                        a0 = fi6.a0(null, null, 2131750448, ri3.s(e));
                    } else {
                        a0 = fi6.a0(null, null, 2131750453, ri3.s(e));
                    }
                    b0.Q(2131624029, 36, a0).j();
                }
                q06Var.v();
                zu2.u(null, 2131753895, new m41((FrameLayout) p30Var.b, p30Var.H0), 2131624188, 36);
                return;
            case 2:
                p30Var.F0(xa7Var);
                q06Var.v();
                return;
            case 3:
                q06Var.v();
                p30Var.B0(xa7Var);
                return;
            case 4:
                q06Var.v();
                p30Var.K0(xa7Var);
                return;
            case 5:
                p30Var.G0(xa7Var, false, new l20(p30Var, xa7Var, q06Var, (byte) 8), false);
                return;
            case 6:
                q06Var.v();
                p30Var.B0(xa7Var);
                return;
            case 7:
                q06Var.v();
                p30Var.K0(xa7Var);
                return;
            default:
                dj7 dj7Var = p30Var.l2;
                TLRPC.Document a = dj7Var.a();
                dj7Var.c.remove(xa7Var);
                if (dj7Var.a() != a) {
                    dj7Var.e();
                }
                p30Var.m2.remove(xa7Var);
                p30Var.p1.f();
                q06Var.v();
                p30Var.J0(false);
                zu2.u(null, 2131753897, new m41((FrameLayout) p30Var.b, p30Var.H0), 2131624053, 36);
                return;
        }
    }

    public l20(p30 p30Var, xa7 xa7Var, q06 q06Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = xa7Var;
        this.d = q06Var;
    }
}
