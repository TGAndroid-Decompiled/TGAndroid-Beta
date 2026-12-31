package defpackage;

import android.view.View;
import org.telegram.messenger.MediaController;
public final class r20 implements o7, hb9 {
    public final byte a;
    public final e40 b;

    public r20(e40 e40Var, byte b) {
        this.a = b;
        this.b = e40Var;
    }

    @Override
    public final boolean f(int i, View view) {
        if (view instanceof f40) {
            e40 e40Var = this.b;
            if (!e40Var.D0()) {
                f40 f40Var = (f40) view;
                e40Var.N0(f40Var, f40Var.getMessageObject());
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void l(int i) {
        byte b = this.a;
        e40 e40Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = e40.S2;
                    if (i < 6) {
                        MediaController.x().k0(true, fArr[i]);
                        e40Var.R0(true);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i != 1 && i != 2) {
                    if (i == 4) {
                        if (oia.O0 == 1) {
                            oia.F(0);
                        } else {
                            oia.F(1);
                        }
                    } else if (oia.O0 == 2) {
                        oia.F(0);
                    } else {
                        oia.F(2);
                    }
                } else {
                    boolean z = oia.K0;
                    if ((z && i == 1) || (oia.J0 && i == 2)) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(i);
                    }
                    e40Var.s1.f();
                    if (z != oia.K0) {
                        e40Var.q1.I0();
                        e40Var.I0(false);
                    }
                }
                e40Var.T0();
                return;
            default:
                e40Var.E0(i);
                return;
        }
    }
}
