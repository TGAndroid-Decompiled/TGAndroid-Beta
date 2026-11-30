package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qe2 implements mub {
    public final byte a;
    public final re2 b;

    public qe2(re2 re2Var, byte b) {
        this.a = b;
        this.b = re2Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        re2 re2Var = this.b;
        switch (b) {
            case 0:
                ye2 ye2Var = re2Var.a;
                ye2Var.R1.H();
                ye2Var.dismiss();
                return;
            default:
                ye2 ye2Var2 = re2Var.a;
                ye2Var2.R1.H();
                ye2Var2.dismiss();
                return;
        }
    }
}
