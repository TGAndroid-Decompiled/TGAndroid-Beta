package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class sf2 extends ImageReceiver {
    public final byte Q1 = 0;
    public final eg2 R1;

    public sf2(eg2 eg2Var) {
        super(null);
        this.R1 = eg2Var;
    }

    @Override
    public final void invalidate() {
        switch (this.Q1) {
            case 0:
                super.invalidate();
                eg2 eg2Var = this.R1;
                if (eg2Var.F9 || eg2Var.f7 || eg2Var.n2() || eg2Var.m2()) {
                    eg2Var.invalidate();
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
        ny8 ny8Var;
        switch (this.Q1) {
            case 1:
                super.r0(iArr);
                eg2 eg2Var = this.R1;
                int[] iArr2 = eg2Var.W0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int M = cn.M(6.0f);
                iArr2[3] = M;
                iArr2[2] = M;
                kg2 kg2Var = eg2Var.A2;
                if (kg2Var != null && (ny8Var = kg2Var.m) != null) {
                    ny8Var.b.r0(iArr2);
                    return;
                }
                return;
            default:
                super.r0(iArr);
                return;
        }
    }

    public sf2(eg2 eg2Var, eg2 eg2Var2) {
        super(eg2Var2);
        this.R1 = eg2Var;
    }
}
