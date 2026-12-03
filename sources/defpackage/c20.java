package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class c20 implements Runnable {
    public final byte a;
    public final g30 b;
    public final u87 c;
    public final dy5 d;

    public c20(g30 g30Var, dy5 dy5Var, u87 u87Var, byte b) {
        this.a = b;
        this.b = g30Var;
        this.d = dy5Var;
        this.c = u87Var;
    }

    @Override
    public final void run() {
        ArrayList t;
        TLRPC.TL_document tL_document;
        String a0;
        byte b = this.a;
        dy5 dy5Var = this.d;
        u87 u87Var = this.c;
        g30 g30Var = this.b;
        switch (b) {
            case 0:
                g30Var.G0(u87Var, true, new b20(g30Var, dy5Var, (byte) 4), false);
                return;
            case 1:
                long e = ygc.h(g30Var.a).e();
                int i = ygc.t0;
                int i2 = g30Var.a;
                if (i != i2) {
                    g30Var.v2.N0(i2);
                }
                if (u87Var.f1() < 0) {
                    if (u87Var.F0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) u87Var.F0();
                        t = null;
                    }
                    dy5Var.v();
                    zt2.v(null, 2131753894, new c41((FrameLayout) g30Var.b, g30Var.H0), 2131624187, 36);
                    return;
                }
                t = en4.t(u87Var);
                tL_document = null;
                int i3 = g30Var.a;
                if (t != null) {
                    dda.B(i3).p0(t, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    dda B = dda.B(i3);
                    bda e2 = bda.e(tL_document, null, u87Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, g30Var.l2, false);
                    e = e;
                    B.q0(e2);
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    c41 b0 = c41.b0(Q);
                    if (e == ygc.h(g30Var.a).e()) {
                        a0 = qf6.M0(2131750451, null);
                    } else if (e > 0) {
                        a0 = qf6.a0(null, null, 2131750450, vh3.s(e));
                    } else {
                        a0 = qf6.a0(null, null, 2131750455, vh3.s(e));
                    }
                    b0.Q(2131624029, 36, a0).j();
                }
                dy5Var.v();
                zt2.v(null, 2131753894, new c41((FrameLayout) g30Var.b, g30Var.H0), 2131624187, 36);
                return;
            case 2:
                g30Var.F0(u87Var);
                dy5Var.v();
                return;
            case 3:
                dy5Var.v();
                g30Var.B0(u87Var);
                return;
            case 4:
                dy5Var.v();
                g30Var.K0(u87Var);
                return;
            case 5:
                g30Var.G0(u87Var, false, new c20(g30Var, u87Var, dy5Var, (byte) 8), false);
                return;
            case 6:
                dy5Var.v();
                g30Var.B0(u87Var);
                return;
            case 7:
                dy5Var.v();
                g30Var.K0(u87Var);
                return;
            default:
                vg7 vg7Var = g30Var.l2;
                TLRPC.Document a = vg7Var.a();
                vg7Var.c.remove(u87Var);
                if (vg7Var.a() != a) {
                    vg7Var.e();
                }
                g30Var.m2.remove(u87Var);
                g30Var.p1.f();
                dy5Var.v();
                g30Var.J0(false);
                zt2.v(null, 2131753896, new c41((FrameLayout) g30Var.b, g30Var.H0), 2131624052, 36);
                return;
        }
    }

    public c20(g30 g30Var, u87 u87Var, dy5 dy5Var, byte b) {
        this.a = b;
        this.b = g30Var;
        this.c = u87Var;
        this.d = dy5Var;
    }
}
