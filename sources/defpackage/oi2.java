package defpackage;

import org.telegram.tgnet.TLRPC;
public final class oi2 implements x9c {
    public final byte a;
    public final y42 b;
    public final ck1 c;

    public oi2(y42 y42Var, ck1 ck1Var, byte b) {
        this.a = b;
        this.b = y42Var;
        this.c = ck1Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        ck1 ck1Var = this.c;
        y42 y42Var = this.b;
        switch (b) {
            case 0:
                y42Var.d();
                ck1Var.a(wallPaper);
                return;
            default:
                y42Var.d();
                ck1Var.a(wallPaper);
                return;
        }
    }
}
