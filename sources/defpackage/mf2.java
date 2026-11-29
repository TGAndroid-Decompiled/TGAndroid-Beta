package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mf2 implements rtb {
    public final byte a;
    public final nf2 b;

    public mf2(nf2 nf2Var, byte b) {
        this.a = b;
        this.b = nf2Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        nf2 nf2Var = this.b;
        switch (b) {
            case 0:
                uf2 uf2Var = nf2Var.a;
                uf2Var.R1.H();
                uf2Var.dismiss();
                return;
            default:
                uf2 uf2Var2 = nf2Var.a;
                uf2Var2.R1.H();
                uf2Var2.dismiss();
                return;
        }
    }
}
