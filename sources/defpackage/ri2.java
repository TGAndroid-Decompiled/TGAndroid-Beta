package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ri2 implements x9c {
    public final byte a;
    public final si2 b;

    public ri2(si2 si2Var, byte b) {
        this.a = b;
        this.b = si2Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        si2 si2Var = this.b;
        switch (b) {
            case 0:
                aj2 aj2Var = si2Var.a;
                aj2Var.Q1.d();
                aj2Var.dismiss();
                return;
            default:
                aj2 aj2Var2 = si2Var.a;
                aj2Var2.Q1.d();
                aj2Var2.dismiss();
                return;
        }
    }
}
