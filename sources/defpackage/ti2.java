package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ti2 implements gbc {
    public final byte a;
    public final ui2 b;

    public ti2(ui2 ui2Var, byte b) {
        this.a = b;
        this.b = ui2Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        ui2 ui2Var = this.b;
        switch (b) {
            case 0:
                cj2 cj2Var = ui2Var.a;
                cj2Var.Q1.d();
                cj2Var.dismiss();
                return;
            default:
                cj2 cj2Var2 = ui2Var.a;
                cj2Var2.Q1.d();
                cj2Var2.dismiss();
                return;
        }
    }
}
