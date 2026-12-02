package defpackage;

import android.view.View;
import org.telegram.messenger.MediaController;
public final class s10 implements m7, cc9 {
    public final byte a;
    public final f30 b;

    public s10(f30 f30Var, byte b) {
        this.a = b;
        this.b = f30Var;
    }

    @Override
    public final boolean c(int i, View view) {
        if (view instanceof g30) {
            f30 f30Var = this.b;
            if (!f30Var.D0()) {
                g30 g30Var = (g30) view;
                f30Var.M0(g30Var, g30Var.getMessageObject());
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void k(int i) {
        byte b = this.a;
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = f30.P2;
                    if (i < 6) {
                        MediaController.y().n0(true, fArr[i]);
                        f30Var.Q0(true);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i != 1 && i != 2) {
                    if (i == 4) {
                        if (mka.N0 == 1) {
                            mka.D(0);
                        } else {
                            mka.D(1);
                        }
                    } else if (mka.N0 == 2) {
                        mka.D(0);
                    } else {
                        mka.D(2);
                    }
                } else {
                    boolean z = mka.J0;
                    if ((z && i == 1) || (mka.I0 && i == 2)) {
                        MediaController.y().m0(0);
                    } else {
                        MediaController.y().m0(i);
                    }
                    f30Var.p1.f();
                    if (z != mka.J0) {
                        f30Var.n1.G0();
                        f30Var.H0(false);
                    }
                }
                f30Var.S0();
                return;
            default:
                f30Var.E0(i);
                return;
        }
    }
}
