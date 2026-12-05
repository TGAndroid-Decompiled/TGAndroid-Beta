package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class c20 implements Runnable {
    public final byte a;
    public final g30 b;
    public final e97 c;
    public final ny5 d;

    public c20(g30 g30Var, ny5 ny5Var, e97 e97Var, byte b) {
        this.a = b;
        this.b = g30Var;
        this.d = ny5Var;
        this.c = e97Var;
    }

    @Override
    public final void run() {
        ArrayList u;
        TLRPC.TL_document tL_document;
        String a0;
        byte b = this.a;
        ny5 ny5Var = this.d;
        e97 e97Var = this.c;
        g30 g30Var = this.b;
        switch (b) {
            case 0:
                g30Var.G0(e97Var, true, new b20(g30Var, ny5Var, (byte) 4), false);
                return;
            case 1:
                long e = nic.h(g30Var.a).e();
                int i = nic.t0;
                int i2 = g30Var.a;
                if (i != i2) {
                    g30Var.v2.N0(i2);
                }
                if (e97Var.f1() < 0) {
                    if (e97Var.F0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) e97Var.F0();
                        u = null;
                    }
                    ny5Var.v();
                    zt2.u(null, 2131753894, new c41((FrameLayout) g30Var.b, g30Var.H0), 2131624187, 36);
                    return;
                }
                u = tg4.u(e97Var);
                tL_document = null;
                int i3 = g30Var.a;
                if (u != null) {
                    kea.B(i3).p0(u, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    kea B = kea.B(i3);
                    iea e2 = iea.e(tL_document, null, e97Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, g30Var.l2, false);
                    e = e;
                    B.q0(e2);
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    c41 b0 = c41.b0(Q);
                    if (e == nic.h(g30Var.a).e()) {
                        a0 = ag6.M0(2131750451, null);
                    } else if (e > 0) {
                        a0 = ag6.a0(null, null, 2131750450, uh3.s(e));
                    } else {
                        a0 = ag6.a0(null, null, 2131750455, uh3.s(e));
                    }
                    b0.Q(2131624029, 36, a0).j();
                }
                ny5Var.v();
                zt2.u(null, 2131753894, new c41((FrameLayout) g30Var.b, g30Var.H0), 2131624187, 36);
                return;
            case 2:
                g30Var.F0(e97Var);
                ny5Var.v();
                return;
            case 3:
                ny5Var.v();
                g30Var.B0(e97Var);
                return;
            case 4:
                ny5Var.v();
                g30Var.K0(e97Var);
                return;
            case 5:
                g30Var.G0(e97Var, false, new c20(g30Var, e97Var, ny5Var, (byte) 8), false);
                return;
            case 6:
                ny5Var.v();
                g30Var.B0(e97Var);
                return;
            case 7:
                ny5Var.v();
                g30Var.K0(e97Var);
                return;
            default:
                fh7 fh7Var = g30Var.l2;
                TLRPC.Document a = fh7Var.a();
                fh7Var.c.remove(e97Var);
                if (fh7Var.a() != a) {
                    fh7Var.e();
                }
                g30Var.m2.remove(e97Var);
                g30Var.p1.f();
                ny5Var.v();
                g30Var.J0(false);
                zt2.u(null, 2131753896, new c41((FrameLayout) g30Var.b, g30Var.H0), 2131624052, 36);
                return;
        }
    }

    public c20(g30 g30Var, e97 e97Var, ny5 ny5Var, byte b) {
        this.a = b;
        this.b = g30Var;
        this.c = e97Var;
        this.d = ny5Var;
    }
}
