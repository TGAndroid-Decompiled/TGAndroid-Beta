package defpackage;

import android.view.View;
import org.telegram.messenger.MediaController;
public final class c20 implements o7, tf9 {
    public final byte a;
    public final p30 b;

    public c20(p30 p30Var, byte b) {
        this.a = b;
        this.b = p30Var;
    }

    @Override
    public final boolean c(int i, View view) {
        if (view instanceof q30) {
            p30 p30Var = this.b;
            if (!p30Var.D0()) {
                q30 q30Var = (q30) view;
                p30Var.M0(q30Var, q30Var.getMessageObject());
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void l(int i) {
        byte b = this.a;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = p30.P2;
                    if (i < 6) {
                        MediaController.y().k0(true, fArr[i]);
                        p30Var.Q0(true);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i != 1 && i != 2) {
                    if (i == 4) {
                        if (goa.O0 == 1) {
                            goa.D(0);
                        } else {
                            goa.D(1);
                        }
                    } else if (goa.O0 == 2) {
                        goa.D(0);
                    } else {
                        goa.D(2);
                    }
                } else {
                    boolean z = goa.K0;
                    if ((z && i == 1) || (goa.J0 && i == 2)) {
                        MediaController.y().j0(0);
                    } else {
                        MediaController.y().j0(i);
                    }
                    p30Var.p1.f();
                    if (z != goa.K0) {
                        p30Var.n1.H0();
                        p30Var.H0(false);
                    }
                }
                p30Var.S0();
                return;
            default:
                p30Var.E0(i);
                return;
        }
    }
}
