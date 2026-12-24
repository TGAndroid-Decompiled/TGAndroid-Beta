package defpackage;

import android.view.View;
import org.telegram.messenger.MediaController;
public final class c20 implements o7, rh9 {
    public final byte a;
    public final p30 b;

    public c20(p30 p30Var, byte b) {
        this.a = b;
        this.b = p30Var;
    }

    @Override
    public final boolean e(int i, View view) {
        if (view instanceof q30) {
            p30 p30Var = this.b;
            if (!p30Var.E0()) {
                q30 q30Var = (q30) view;
                p30Var.N0(q30Var, q30Var.getMessageObject());
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void k(int i) {
        byte b = this.a;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = p30.P2;
                    if (i < 6) {
                        MediaController.y().k0(true, fArr[i]);
                        p30Var.R0(true);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i != 1 && i != 2) {
                    if (i == 4) {
                        if (hqa.P0 == 1) {
                            hqa.F(0);
                        } else {
                            hqa.F(1);
                        }
                    } else if (hqa.P0 == 2) {
                        hqa.F(0);
                    } else {
                        hqa.F(2);
                    }
                } else {
                    boolean z = hqa.L0;
                    if ((z && i == 1) || (hqa.K0 && i == 2)) {
                        MediaController.y().j0(0);
                    } else {
                        MediaController.y().j0(i);
                    }
                    p30Var.p1.f();
                    if (z != hqa.L0) {
                        p30Var.n1.I0();
                        p30Var.I0(false);
                    }
                }
                p30Var.T0();
                return;
            default:
                p30Var.F0(i);
                return;
        }
    }
}
