package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class rf2 extends ImageReceiver {
    public final byte Q1 = 0;
    public final dg2 R1;

    public rf2(dg2 dg2Var) {
        super(null);
        this.R1 = dg2Var;
    }

    @Override
    public final void invalidate() {
        switch (this.Q1) {
            case 0:
                super.invalidate();
                dg2 dg2Var = this.R1;
                if (dg2Var.F9 || dg2Var.f7 || dg2Var.n2() || dg2Var.m2()) {
                    dg2Var.invalidate();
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
        nx8 nx8Var;
        switch (this.Q1) {
            case 1:
                super.r0(iArr);
                dg2 dg2Var = this.R1;
                int[] iArr2 = dg2Var.W0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int M = cn.M(6.0f);
                iArr2[3] = M;
                iArr2[2] = M;
                jg2 jg2Var = dg2Var.A2;
                if (jg2Var != null && (nx8Var = jg2Var.m) != null) {
                    nx8Var.b.r0(iArr2);
                    return;
                }
                return;
            default:
                super.r0(iArr);
                return;
        }
    }

    public rf2(dg2 dg2Var, dg2 dg2Var2) {
        super(dg2Var2);
        this.R1 = dg2Var;
    }
}
