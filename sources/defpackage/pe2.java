package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pe2 implements etb {
    public final byte a;
    public final qe2 b;

    public pe2(qe2 qe2Var, byte b) {
        this.a = b;
        this.b = qe2Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        qe2 qe2Var = this.b;
        switch (b) {
            case 0:
                xe2 xe2Var = qe2Var.a;
                xe2Var.R1.H();
                xe2Var.dismiss();
                return;
            default:
                xe2 xe2Var2 = qe2Var.a;
                xe2Var2.R1.H();
                xe2Var2.dismiss();
                return;
        }
    }
}
