package defpackage;

import android.view.View;
import org.telegram.messenger.MediaController;
public final class t10 implements n7, jd9 {
    public final byte a;
    public final g30 b;

    public t10(g30 g30Var, byte b) {
        this.a = b;
        this.b = g30Var;
    }

    @Override
    public final boolean c(int i, View view) {
        if (view instanceof h30) {
            g30 g30Var = this.b;
            if (!g30Var.D0()) {
                h30 h30Var = (h30) view;
                g30Var.M0(h30Var, h30Var.getMessageObject());
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void h(int i) {
        byte b = this.a;
        g30 g30Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = g30.P2;
                    if (i < 6) {
                        MediaController.z().o0(true, fArr[i]);
                        g30Var.Q0(true);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i != 1 && i != 2) {
                    if (i == 4) {
                        if (tla.N0 == 1) {
                            tla.D(0);
                        } else {
                            tla.D(1);
                        }
                    } else if (tla.N0 == 2) {
                        tla.D(0);
                    } else {
                        tla.D(2);
                    }
                } else {
                    boolean z = tla.J0;
                    if ((z && i == 1) || (tla.I0 && i == 2)) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(i);
                    }
                    g30Var.p1.f();
                    if (z != tla.J0) {
                        g30Var.n1.G0();
                        g30Var.H0(false);
                    }
                }
                g30Var.S0();
                return;
            default:
                g30Var.E0(i);
                return;
        }
    }
}
