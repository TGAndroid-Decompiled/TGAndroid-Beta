package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class u30 implements Runnable {
    public final byte a;
    public final y40 b;
    public final vh7 c;
    public final y66 d;

    public u30(y40 y40Var, y66 y66Var, vh7 vh7Var, byte b) {
        this.a = b;
        this.b = y40Var;
        this.d = y66Var;
        this.c = vh7Var;
    }

    @Override
    public final void run() {
        ArrayList s;
        TLRPC.TL_document tL_document;
        String a0;
        byte b = this.a;
        y66 y66Var = this.d;
        vh7 vh7Var = this.c;
        y40 y40Var = this.b;
        switch (b) {
            case 0:
                y40Var.H0(vh7Var, true, new t30(y40Var, y66Var, (byte) 4), false);
                return;
            case 1:
                long e = mfe.h(y40Var.a).e();
                int i = mfe.w0;
                int i2 = y40Var.a;
                if (i != i2) {
                    y40Var.y2.P0(i2);
                }
                if (vh7Var.i1() < 0) {
                    if (vh7Var.I0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) vh7Var.I0();
                        s = null;
                    }
                    y66Var.v();
                    sw2.v(null, 2131753863, new x51((FrameLayout) y40Var.b, y40Var.K0), 2131624202, 36);
                    return;
                }
                s = qz6.s(vh7Var);
                tL_document = null;
                int i3 = y40Var.a;
                if (s != null) {
                    wpa.B(i3).p0(s, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    wpa B = wpa.B(i3);
                    upa e2 = upa.e(tL_document, null, vh7Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, y40Var.o2, false);
                    e = e;
                    B.q0(e2);
                }
                e R = LaunchActivity.R();
                if (R != null) {
                    x51 b0 = x51.b0(R);
                    if (e == mfe.h(y40Var.a).e()) {
                        a0 = qo6.M0(2131750378, null);
                    } else if (e > 0) {
                        a0 = qo6.a0(null, null, 2131750377, dm3.s(e));
                    } else {
                        a0 = qo6.a0(null, null, 2131750382, dm3.s(e));
                    }
                    b0.Q(2131624029, 36, a0).j();
                }
                y66Var.v();
                sw2.v(null, 2131753863, new x51((FrameLayout) y40Var.b, y40Var.K0), 2131624202, 36);
                return;
            case 2:
                y40Var.G0(vh7Var);
                y66Var.v();
                return;
            case 3:
                y66Var.v();
                y40Var.C0(vh7Var);
                return;
            case 4:
                y66Var.v();
                y40Var.L0(vh7Var);
                return;
            case 5:
                y40Var.H0(vh7Var, false, new u30(y40Var, vh7Var, y66Var, (byte) 8), false);
                return;
            case 6:
                y66Var.v();
                y40Var.C0(vh7Var);
                return;
            case 7:
                y66Var.v();
                y40Var.L0(vh7Var);
                return;
            default:
                fq7 fq7Var = y40Var.o2;
                TLRPC.Document a = fq7Var.a();
                fq7Var.c.remove(vh7Var);
                if (fq7Var.a() != a) {
                    fq7Var.e();
                }
                y40Var.p2.remove(vh7Var);
                y40Var.s1.f();
                y66Var.v();
                y40Var.K0(false);
                sw2.v(null, 2131753865, new x51((FrameLayout) y40Var.b, y40Var.K0), 2131624068, 36);
                return;
        }
    }

    public u30(y40 y40Var, vh7 vh7Var, y66 y66Var, byte b) {
        this.a = b;
        this.b = y40Var;
        this.c = vh7Var;
        this.d = y66Var;
    }
}
