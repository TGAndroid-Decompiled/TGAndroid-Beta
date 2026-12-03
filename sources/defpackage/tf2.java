package defpackage;

import org.telegram.tgnet.TLRPC;
public final class tf2 implements lwb {
    public final byte a;
    public final w22 b;
    public final bi1 c;

    public tf2(w22 w22Var, bi1 bi1Var, byte b) {
        this.a = b;
        this.b = w22Var;
        this.c = bi1Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        bi1 bi1Var = this.c;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                w22Var.d();
                bi1Var.a(wallPaper);
                return;
            default:
                w22Var.d();
                bi1Var.a(wallPaper);
                return;
        }
    }
}
