package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ki2 implements iud {
    public final byte a;
    public final li2 b;

    public ki2(li2 li2Var, byte b) {
        this.a = b;
        this.b = li2Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        li2 li2Var = this.b;
        switch (b) {
            case 0:
                ti2 ti2Var = li2Var.a;
                ti2Var.Q1.d();
                ti2Var.dismiss();
                return;
            default:
                ti2 ti2Var2 = li2Var.a;
                ti2Var2.Q1.d();
                ti2Var2.dismiss();
                return;
        }
    }
}
