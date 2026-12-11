package defpackage;

import org.telegram.tgnet.TLRPC;
public final class eg2 implements yyb {
    public final byte a;
    public final fg2 b;

    public eg2(fg2 fg2Var, byte b) {
        this.a = b;
        this.b = fg2Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        fg2 fg2Var = this.b;
        switch (b) {
            case 0:
                mg2 mg2Var = fg2Var.a;
                mg2Var.N1.d();
                mg2Var.dismiss();
                return;
            default:
                mg2 mg2Var2 = fg2Var.a;
                mg2Var2.N1.d();
                mg2Var2.dismiss();
                return;
        }
    }
}
