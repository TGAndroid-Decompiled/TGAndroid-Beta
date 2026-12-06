package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class h20 implements Runnable {
    public final byte a;
    public final l30 b;
    public final k97 c;
    public final sy5 d;

    public h20(l30 l30Var, sy5 sy5Var, k97 k97Var, byte b) {
        this.a = b;
        this.b = l30Var;
        this.d = sy5Var;
        this.c = k97Var;
    }

    @Override
    public final void run() {
        ArrayList t;
        TLRPC.TL_document tL_document;
        String a0;
        byte b = this.a;
        sy5 sy5Var = this.d;
        k97 k97Var = this.c;
        l30 l30Var = this.b;
        switch (b) {
            case 0:
                l30Var.G0(k97Var, true, new g20(l30Var, sy5Var, (byte) 4), false);
                return;
            case 1:
                long e = uic.h(l30Var.a).e();
                int i = uic.t0;
                int i2 = l30Var.a;
                if (i != i2) {
                    l30Var.v2.N0(i2);
                }
                if (k97Var.f1() < 0) {
                    if (k97Var.F0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) k97Var.F0();
                        t = null;
                    }
                    sy5Var.v();
                    gu2.u(null, 2131753894, new h41((FrameLayout) l30Var.b, l30Var.H0), 2131624188, 36);
                    return;
                }
                t = xg4.t(k97Var);
                tL_document = null;
                int i3 = l30Var.a;
                if (t != null) {
                    vea.B(i3).p0(t, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    vea B = vea.B(i3);
                    tea e2 = tea.e(tL_document, null, k97Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, l30Var.l2, false);
                    e = e;
                    B.q0(e2);
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    h41 b0 = h41.b0(Q);
                    if (e == uic.h(l30Var.a).e()) {
                        a0 = fg6.M0(2131750452, null);
                    } else if (e > 0) {
                        a0 = fg6.a0(null, null, 2131750451, ai3.s(e));
                    } else {
                        a0 = fg6.a0(null, null, 2131750456, ai3.s(e));
                    }
                    b0.Q(2131624029, 36, a0).j();
                }
                sy5Var.v();
                gu2.u(null, 2131753894, new h41((FrameLayout) l30Var.b, l30Var.H0), 2131624188, 36);
                return;
            case 2:
                l30Var.F0(k97Var);
                sy5Var.v();
                return;
            case 3:
                sy5Var.v();
                l30Var.B0(k97Var);
                return;
            case 4:
                sy5Var.v();
                l30Var.K0(k97Var);
                return;
            case 5:
                l30Var.G0(k97Var, false, new h20(l30Var, k97Var, sy5Var, (byte) 8), false);
                return;
            case 6:
                sy5Var.v();
                l30Var.B0(k97Var);
                return;
            case 7:
                sy5Var.v();
                l30Var.K0(k97Var);
                return;
            default:
                lh7 lh7Var = l30Var.l2;
                TLRPC.Document a = lh7Var.a();
                lh7Var.c.remove(k97Var);
                if (lh7Var.a() != a) {
                    lh7Var.e();
                }
                l30Var.m2.remove(k97Var);
                l30Var.p1.f();
                sy5Var.v();
                l30Var.J0(false);
                gu2.u(null, 2131753896, new h41((FrameLayout) l30Var.b, l30Var.H0), 2131624053, 36);
                return;
        }
    }

    public h20(l30 l30Var, k97 k97Var, sy5 sy5Var, byte b) {
        this.a = b;
        this.b = l30Var;
        this.c = k97Var;
        this.d = sy5Var;
    }
}
