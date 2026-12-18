package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class v20 implements Runnable {
    public final byte a;
    public final z30 b;
    public final ug7 c;
    public final y56 d;

    public v20(z30 z30Var, y56 y56Var, ug7 ug7Var, byte b) {
        this.a = b;
        this.b = z30Var;
        this.d = y56Var;
        this.c = ug7Var;
    }

    @Override
    public final void run() {
        ArrayList r;
        TLRPC.TL_document tL_document;
        String a0;
        byte b = this.a;
        y56 y56Var = this.d;
        ug7 ug7Var = this.c;
        z30 z30Var = this.b;
        switch (b) {
            case 0:
                z30Var.G0(ug7Var, true, new u20(z30Var, y56Var, (byte) 4), false);
                return;
            case 1:
                long e = ztc.h(z30Var.a).e();
                int i = ztc.w0;
                int i2 = z30Var.a;
                if (i != i2) {
                    z30Var.y2.N0(i2);
                }
                if (ug7Var.f1() < 0) {
                    if (ug7Var.F0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) ug7Var.F0();
                        r = null;
                    }
                    y56Var.v();
                    xv2.v(null, 2131753895, new d51((FrameLayout) z30Var.b, z30Var.K0), 2131624201, 36);
                    return;
                }
                r = ny6.r(ug7Var);
                tL_document = null;
                int i3 = z30Var.a;
                if (r != null) {
                    noa.B(i3).p0(r, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    noa B = noa.B(i3);
                    loa e2 = loa.e(tL_document, null, ug7Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, z30Var.o2, false);
                    e = e;
                    B.q0(e2);
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    d51 b0 = d51.b0(Q);
                    if (e == ztc.h(z30Var.a).e()) {
                        a0 = on6.M0(2131750425, null);
                    } else if (e > 0) {
                        a0 = on6.a0(null, null, 2131750424, gl3.s(e));
                    } else {
                        a0 = on6.a0(null, null, 2131750429, gl3.s(e));
                    }
                    b0.Q(2131624029, 36, a0).j();
                }
                y56Var.v();
                xv2.v(null, 2131753895, new d51((FrameLayout) z30Var.b, z30Var.K0), 2131624201, 36);
                return;
            case 2:
                z30Var.F0(ug7Var);
                y56Var.v();
                return;
            case 3:
                y56Var.v();
                z30Var.B0(ug7Var);
                return;
            case 4:
                y56Var.v();
                z30Var.K0(ug7Var);
                return;
            case 5:
                z30Var.G0(ug7Var, false, new v20(z30Var, ug7Var, y56Var, (byte) 8), false);
                return;
            case 6:
                y56Var.v();
                z30Var.B0(ug7Var);
                return;
            case 7:
                y56Var.v();
                z30Var.K0(ug7Var);
                return;
            default:
                zo7 zo7Var = z30Var.o2;
                TLRPC.Document a = zo7Var.a();
                zo7Var.c.remove(ug7Var);
                if (zo7Var.a() != a) {
                    zo7Var.e();
                }
                z30Var.p2.remove(ug7Var);
                z30Var.s1.f();
                y56Var.v();
                z30Var.J0(false);
                xv2.v(null, 2131753897, new d51((FrameLayout) z30Var.b, z30Var.K0), 2131624067, 36);
                return;
        }
    }

    public v20(z30 z30Var, ug7 ug7Var, y56 y56Var, byte b) {
        this.a = b;
        this.b = z30Var;
        this.c = ug7Var;
        this.d = y56Var;
    }
}
