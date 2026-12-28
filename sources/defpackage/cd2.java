package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class cd2 extends ImageReceiver {
    public final byte Q1 = 0;
    public final od2 R1;

    public cd2(od2 od2Var) {
        super(null);
        this.R1 = od2Var;
    }

    @Override
    public final void invalidate() {
        switch (this.Q1) {
            case 0:
                super.invalidate();
                od2 od2Var = this.R1;
                if (od2Var.F9 || od2Var.f7 || od2Var.o2() || od2Var.n2()) {
                    od2Var.invalidate();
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
        yp8 yp8Var;
        switch (this.Q1) {
            case 1:
                super.q0(iArr);
                od2 od2Var = this.R1;
                int[] iArr2 = od2Var.W0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int M = nm.M(6.0f);
                iArr2[3] = M;
                iArr2[2] = M;
                ud2 ud2Var = od2Var.A2;
                if (ud2Var != null && (yp8Var = ud2Var.m) != null) {
                    yp8Var.b.q0(iArr2);
                    return;
                }
                return;
            default:
                super.q0(iArr);
                return;
        }
    }

    public cd2(od2 od2Var, od2 od2Var2) {
        super(od2Var2);
        this.R1 = od2Var;
    }
}
