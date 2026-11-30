package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class d10 implements Runnable {
    public final byte a;
    public final i20 b;
    public final y57 c;
    public final gv5 d;

    public d10(i20 i20Var, gv5 gv5Var, y57 y57Var, byte b) {
        this.a = b;
        this.b = i20Var;
        this.d = gv5Var;
        this.c = y57Var;
    }

    @Override
    public final void run() {
        ArrayList t;
        TLRPC.TL_document tL_document;
        String a0;
        byte b = this.a;
        gv5 gv5Var = this.d;
        y57 y57Var = this.c;
        i20 i20Var = this.b;
        switch (b) {
            case 0:
                i20Var.M0(y57Var, true, new c10(i20Var, gv5Var, (byte) 4), false);
                return;
            case 1:
                long e = pdc.h(i20Var.a).e();
                int i = pdc.t0;
                int i2 = i20Var.a;
                if (i != i2) {
                    i20Var.z2.N0(i2);
                }
                if (y57Var.e1() < 0) {
                    if (y57Var.F0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) y57Var.F0();
                        t = null;
                    }
                    gv5Var.v();
                    ks2.v(null, 2131753894, new e31((FrameLayout) i20Var.b, i20Var.J0), 2131624187, 36);
                    return;
                }
                t = me4.t(y57Var);
                tL_document = null;
                int i3 = i20Var.a;
                if (t != null) {
                    eaa.B(i3).p0(t, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    eaa B = eaa.B(i3);
                    caa e2 = caa.e(tL_document, null, y57Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, i20Var.p2, false);
                    e = e;
                    B.q0(e2);
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    e31 b0 = e31.b0(Q);
                    if (e == pdc.h(i20Var.a).e()) {
                        a0 = sc6.M0(2131750451, null);
                    } else if (e > 0) {
                        a0 = sc6.a0(null, null, 2131750450, fg3.s(e));
                    } else {
                        a0 = sc6.a0(null, null, 2131750455, fg3.s(e));
                    }
                    b0.Q(2131624029, 36, a0).j();
                }
                gv5Var.v();
                ks2.v(null, 2131753894, new e31((FrameLayout) i20Var.b, i20Var.J0), 2131624187, 36);
                return;
            case 2:
                i20Var.L0(y57Var);
                gv5Var.v();
                return;
            case 3:
                gv5Var.v();
                i20Var.H0(y57Var);
                return;
            case 4:
                gv5Var.v();
                i20Var.Q0(y57Var);
                return;
            case 5:
                i20Var.M0(y57Var, false, new d10(i20Var, y57Var, gv5Var, (byte) 8), false);
                return;
            case 6:
                gv5Var.v();
                i20Var.H0(y57Var);
                return;
            case 7:
                gv5Var.v();
                i20Var.Q0(y57Var);
                return;
            default:
                xd7 xd7Var = i20Var.p2;
                TLRPC.Document a = xd7Var.a();
                xd7Var.c.remove(y57Var);
                if (xd7Var.a() != a) {
                    xd7Var.e();
                }
                i20Var.q2.remove(y57Var);
                i20Var.t1.f();
                gv5Var.v();
                i20Var.P0(false);
                ks2.v(null, 2131753896, new e31((FrameLayout) i20Var.b, i20Var.J0), 2131624052, 36);
                return;
        }
    }

    public d10(i20 i20Var, y57 y57Var, gv5 gv5Var, byte b) {
        this.a = b;
        this.b = i20Var;
        this.c = y57Var;
        this.d = gv5Var;
    }
}
