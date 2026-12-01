package defpackage;

import android.view.View;
import org.telegram.messenger.MediaController;
public final class f10 implements m7, gb9 {
    public final byte a;
    public final s20 b;

    public f10(s20 s20Var, byte b) {
        this.a = b;
        this.b = s20Var;
    }

    @Override
    public final boolean c(int i, View view) {
        if (view instanceof t20) {
            s20 s20Var = this.b;
            if (!s20Var.D0()) {
                t20 t20Var = (t20) view;
                s20Var.M0(t20Var, t20Var.getMessageObject());
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void m(int i) {
        byte b = this.a;
        s20 s20Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = s20.P2;
                    if (i < 6) {
                        MediaController.z().o0(true, fArr[i]);
                        s20Var.Q0(true);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i != 1 && i != 2) {
                    if (i == 4) {
                        if (sja.O0 == 1) {
                            sja.D(0);
                        } else {
                            sja.D(1);
                        }
                    } else if (sja.O0 == 2) {
                        sja.D(0);
                    } else {
                        sja.D(2);
                    }
                } else {
                    boolean z = sja.K0;
                    if ((z && i == 1) || (sja.J0 && i == 2)) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(i);
                    }
                    s20Var.p1.f();
                    if (z != sja.K0) {
                        s20Var.n1.G0();
                        s20Var.H0(false);
                    }
                }
                s20Var.S0();
                return;
            default:
                s20Var.E0(i);
                return;
        }
    }
}
