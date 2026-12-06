package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bg2 implements iyb {
    public final byte a;
    public final cg2 b;

    public bg2(cg2 cg2Var, byte b) {
        this.a = b;
        this.b = cg2Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        cg2 cg2Var = this.b;
        switch (b) {
            case 0:
                jg2 jg2Var = cg2Var.a;
                jg2Var.N1.d();
                jg2Var.dismiss();
                return;
            default:
                jg2 jg2Var2 = cg2Var.a;
                jg2Var2.N1.d();
                jg2Var2.dismiss();
                return;
        }
    }
}
