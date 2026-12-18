package defpackage;

import android.view.View;
import org.telegram.messenger.MediaController;
public final class m20 implements o7, rm9 {
    public final byte a;
    public final z30 b;

    public m20(z30 z30Var, byte b) {
        this.a = b;
        this.b = z30Var;
    }

    @Override
    public final boolean d(int i, View view) {
        if (view instanceof a40) {
            z30 z30Var = this.b;
            if (!z30Var.D0()) {
                a40 a40Var = (a40) view;
                z30Var.M0(a40Var, a40Var.getMessageObject());
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void g(int i) {
        byte b = this.a;
        z30 z30Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = z30.S2;
                    if (i < 6) {
                        MediaController.x().k0(true, fArr[i]);
                        z30Var.Q0(true);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i != 1 && i != 2) {
                    if (i == 4) {
                        if (hwa.O0 == 1) {
                            hwa.D(0);
                        } else {
                            hwa.D(1);
                        }
                    } else if (hwa.O0 == 2) {
                        hwa.D(0);
                    } else {
                        hwa.D(2);
                    }
                } else {
                    boolean z = hwa.K0;
                    if ((z && i == 1) || (hwa.J0 && i == 2)) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(i);
                    }
                    z30Var.s1.f();
                    if (z != hwa.K0) {
                        z30Var.q1.I0();
                        z30Var.H0(false);
                    }
                }
                z30Var.S0();
                return;
            default:
                z30Var.E0(i);
                return;
        }
    }
}
