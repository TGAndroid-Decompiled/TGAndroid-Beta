package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ng2 implements o0c {
    public final byte a;
    public final og2 b;

    public ng2(og2 og2Var, byte b) {
        this.a = b;
        this.b = og2Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        og2 og2Var = this.b;
        switch (b) {
            case 0:
                vg2 vg2Var = og2Var.a;
                vg2Var.N1.d();
                vg2Var.dismiss();
                return;
            default:
                vg2 vg2Var2 = og2Var.a;
                vg2Var2.N1.d();
                vg2Var2.dismiss();
                return;
        }
    }
}
