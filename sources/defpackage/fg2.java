package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fg2 implements czb {
    public final byte a;
    public final gg2 b;

    public fg2(gg2 gg2Var, byte b) {
        this.a = b;
        this.b = gg2Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        gg2 gg2Var = this.b;
        switch (b) {
            case 0:
                ng2 ng2Var = gg2Var.a;
                ng2Var.N1.d();
                ng2Var.dismiss();
                return;
            default:
                ng2 ng2Var2 = gg2Var.a;
                ng2Var2.N1.d();
                ng2Var2.dismiss();
                return;
        }
    }
}
