package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class dd2 extends ImageReceiver {
    public final byte Q1 = 0;
    public final pd2 R1;

    public dd2(pd2 pd2Var) {
        super(null);
        this.R1 = pd2Var;
    }

    @Override
    public final void invalidate() {
        switch (this.Q1) {
            case 0:
                super.invalidate();
                pd2 pd2Var = this.R1;
                if (pd2Var.S9 || pd2Var.f7 || pd2Var.q2() || pd2Var.p2()) {
                    pd2Var.invalidate();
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
        qr8 qr8Var;
        switch (this.Q1) {
            case 1:
                super.q0(iArr);
                pd2 pd2Var = this.R1;
                int[] iArr2 = pd2Var.W0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int M = nm.M(6.0f);
                iArr2[3] = M;
                iArr2[2] = M;
                vd2 vd2Var = pd2Var.A2;
                if (vd2Var != null && (qr8Var = vd2Var.m) != null) {
                    qr8Var.b.q0(iArr2);
                    return;
                }
                return;
            default:
                super.q0(iArr);
                return;
        }
    }

    public dd2(pd2 pd2Var, pd2 pd2Var2) {
        super(pd2Var2);
        this.R1 = pd2Var;
    }
}
