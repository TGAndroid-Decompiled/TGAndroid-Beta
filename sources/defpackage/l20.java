package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class l20 implements Runnable {
    public final byte a;
    public final p30 b;
    public final db7 c;
    public final v06 d;

    public l20(p30 p30Var, v06 v06Var, db7 db7Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.d = v06Var;
        this.c = db7Var;
    }

    @Override
    public final void run() {
        ArrayList t;
        TLRPC.TL_document tL_document;
        String a0;
        byte b = this.a;
        v06 v06Var = this.d;
        db7 db7Var = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                p30Var.G0(db7Var, true, new k20(p30Var, v06Var, (byte) 4), false);
                return;
            case 1:
                long e = ilc.h(p30Var.a).e();
                int i = ilc.t0;
                int i2 = p30Var.a;
                if (i != i2) {
                    p30Var.v2.N0(i2);
                }
                if (db7Var.f1() < 0) {
                    if (db7Var.F0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) db7Var.F0();
                        t = null;
                    }
                    v06Var.v();
                    zu2.u(null, 2131753895, new m41((FrameLayout) p30Var.b, p30Var.H0), 2131624188, 36);
                    return;
                }
                t = jo4.t(db7Var);
                tL_document = null;
                int i3 = p30Var.a;
                if (t != null) {
                    tga.B(i3).p0(t, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    tga B = tga.B(i3);
                    rga e2 = rga.e(tL_document, null, db7Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, p30Var.l2, false);
                    e = e;
                    B.q0(e2);
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    m41 b0 = m41.b0(Q);
                    if (e == ilc.h(p30Var.a).e()) {
                        a0 = ki6.M0(2131750449, null);
                    } else if (e > 0) {
                        a0 = ki6.a0(null, null, 2131750448, si3.s(e));
                    } else {
                        a0 = ki6.a0(null, null, 2131750453, si3.s(e));
                    }
                    b0.Q(2131624029, 36, a0).j();
                }
                v06Var.v();
                zu2.u(null, 2131753895, new m41((FrameLayout) p30Var.b, p30Var.H0), 2131624188, 36);
                return;
            case 2:
                p30Var.F0(db7Var);
                v06Var.v();
                return;
            case 3:
                v06Var.v();
                p30Var.B0(db7Var);
                return;
            case 4:
                v06Var.v();
                p30Var.K0(db7Var);
                return;
            case 5:
                p30Var.G0(db7Var, false, new l20(p30Var, db7Var, v06Var, (byte) 8), false);
                return;
            case 6:
                v06Var.v();
                p30Var.B0(db7Var);
                return;
            case 7:
                v06Var.v();
                p30Var.K0(db7Var);
                return;
            default:
                jj7 jj7Var = p30Var.l2;
                TLRPC.Document a = jj7Var.a();
                jj7Var.c.remove(db7Var);
                if (jj7Var.a() != a) {
                    jj7Var.e();
                }
                p30Var.m2.remove(db7Var);
                p30Var.p1.f();
                v06Var.v();
                p30Var.J0(false);
                zu2.u(null, 2131753897, new m41((FrameLayout) p30Var.b, p30Var.H0), 2131624053, 36);
                return;
        }
    }

    public l20(p30 p30Var, db7 db7Var, v06 v06Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = db7Var;
        this.d = v06Var;
    }
}
