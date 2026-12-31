package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class vb2 extends ImageReceiver {
    public final byte Q1 = 0;
    public final hc2 R1;

    public vb2(hc2 hc2Var) {
        super(null);
        this.R1 = hc2Var;
    }

    @Override
    public final void invalidate() {
        switch (this.Q1) {
            case 0:
                super.invalidate();
                hc2 hc2Var = this.R1;
                if (hc2Var.S9 || hc2Var.f7 || hc2Var.q2() || hc2Var.p2()) {
                    hc2Var.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void q0(int[] iArr) {
        wm8 wm8Var;
        switch (this.Q1) {
            case 1:
                super.q0(iArr);
                hc2 hc2Var = this.R1;
                int[] iArr2 = hc2Var.W0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int M = pm.M(6.0f);
                iArr2[3] = M;
                iArr2[2] = M;
                mc2 mc2Var = hc2Var.A2;
                if (mc2Var != null && (wm8Var = mc2Var.m) != null) {
                    wm8Var.b.q0(iArr2);
                    return;
                }
                return;
            default:
                super.q0(iArr);
                return;
        }
    }

    public vb2(hc2 hc2Var, hc2 hc2Var2) {
        super(hc2Var2);
        this.R1 = hc2Var;
    }
}
