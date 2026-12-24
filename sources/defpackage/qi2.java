package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qi2 implements gbc {
    public final byte a;
    public final a52 b;
    public final ek1 c;

    public qi2(a52 a52Var, ek1 ek1Var, byte b) {
        this.a = b;
        this.b = a52Var;
        this.c = ek1Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        ek1 ek1Var = this.c;
        a52 a52Var = this.b;
        switch (b) {
            case 0:
                a52Var.d();
                ek1Var.a(wallPaper);
                return;
            default:
                a52Var.d();
                ek1Var.a(wallPaper);
                return;
        }
    }
}
