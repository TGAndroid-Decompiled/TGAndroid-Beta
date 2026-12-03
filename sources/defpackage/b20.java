package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class b20 implements Runnable {
    public final byte a;
    public final f30 b;
    public final s87 c;
    public final by5 d;

    public b20(f30 f30Var, by5 by5Var, s87 s87Var, byte b) {
        this.a = b;
        this.b = f30Var;
        this.d = by5Var;
        this.c = s87Var;
    }

    @Override
    public final void run() {
        ArrayList t;
        TLRPC.TL_document tL_document;
        String a0;
        byte b = this.a;
        by5 by5Var = this.d;
        s87 s87Var = this.c;
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                f30Var.G0(s87Var, true, new a20(f30Var, by5Var, (byte) 4), false);
                return;
            case 1:
                long e = xgc.h(f30Var.a).e();
                int i = xgc.t0;
                int i2 = f30Var.a;
                if (i != i2) {
                    f30Var.v2.N0(i2);
                }
                if (s87Var.e1() < 0) {
                    if (s87Var.F0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) s87Var.F0();
                        t = null;
                    }
                    by5Var.v();
                    wt2.v(null, 2131753894, new b41((FrameLayout) f30Var.b, f30Var.H0), 2131624187, 36);
                    return;
                }
                t = ig4.t(s87Var);
                tL_document = null;
                int i3 = f30Var.a;
                if (t != null) {
                    cda.B(i3).p0(t, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    cda B = cda.B(i3);
                    ada e2 = ada.e(tL_document, null, s87Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, f30Var.l2, false);
                    e = e;
                    B.q0(e2);
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    b41 b0 = b41.b0(Q);
                    if (e == xgc.h(f30Var.a).e()) {
                        a0 = of6.M0(2131750451, null);
                    } else if (e > 0) {
                        a0 = of6.a0(null, null, 2131750450, uh3.s(e));
                    } else {
                        a0 = of6.a0(null, null, 2131750455, uh3.s(e));
                    }
                    b0.Q(2131624029, 36, a0).j();
                }
                by5Var.v();
                wt2.v(null, 2131753894, new b41((FrameLayout) f30Var.b, f30Var.H0), 2131624187, 36);
                return;
            case 2:
                f30Var.F0(s87Var);
                by5Var.v();
                return;
            case 3:
                by5Var.v();
                f30Var.B0(s87Var);
                return;
            case 4:
                by5Var.v();
                f30Var.K0(s87Var);
                return;
            case 5:
                f30Var.G0(s87Var, false, new b20(f30Var, s87Var, by5Var, (byte) 8), false);
                return;
            case 6:
                by5Var.v();
                f30Var.B0(s87Var);
                return;
            case 7:
                by5Var.v();
                f30Var.K0(s87Var);
                return;
            default:
                tg7 tg7Var = f30Var.l2;
                TLRPC.Document a = tg7Var.a();
                tg7Var.c.remove(s87Var);
                if (tg7Var.a() != a) {
                    tg7Var.e();
                }
                f30Var.m2.remove(s87Var);
                f30Var.p1.f();
                by5Var.v();
                f30Var.J0(false);
                wt2.v(null, 2131753896, new b41((FrameLayout) f30Var.b, f30Var.H0), 2131624052, 36);
                return;
        }
    }

    public b20(f30 f30Var, s87 s87Var, by5 by5Var, byte b) {
        this.a = b;
        this.b = f30Var;
        this.c = s87Var;
        this.d = by5Var;
    }
}
