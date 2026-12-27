package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class kf2 extends ImageReceiver {
    public final byte Q1 = 0;
    public final wf2 R1;

    public kf2(wf2 wf2Var) {
        super(null);
        this.R1 = wf2Var;
    }

    @Override
    public final void invalidate() {
        switch (this.Q1) {
            case 0:
                super.invalidate();
                wf2 wf2Var = this.R1;
                if (wf2Var.F9 || wf2Var.f7 || wf2Var.o2() || wf2Var.n2()) {
                    wf2Var.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void r0(int[] iArr) {
        iy8 iy8Var;
        switch (this.Q1) {
            case 1:
                super.r0(iArr);
                wf2 wf2Var = this.R1;
                int[] iArr2 = wf2Var.W0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int M = an.M(6.0f);
                iArr2[3] = M;
                iArr2[2] = M;
                cg2 cg2Var = wf2Var.A2;
                if (cg2Var != null && (iy8Var = cg2Var.m) != null) {
                    iy8Var.b.r0(iArr2);
                    return;
                }
                return;
            default:
                super.r0(iArr);
                return;
        }
    }

    public kf2(wf2 wf2Var, wf2 wf2Var2) {
        super(wf2Var2);
        this.R1 = wf2Var;
    }
}
