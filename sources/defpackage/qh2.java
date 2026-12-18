package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qh2 implements e9c {
    public final byte a;
    public final rh2 b;

    public qh2(rh2 rh2Var, byte b) {
        this.a = b;
        this.b = rh2Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        rh2 rh2Var = this.b;
        switch (b) {
            case 0:
                yh2 yh2Var = rh2Var.a;
                yh2Var.Q1.d();
                yh2Var.dismiss();
                return;
            default:
                yh2 yh2Var2 = rh2Var.a;
                yh2Var2.Q1.d();
                yh2Var2.dismiss();
                return;
        }
    }
}
