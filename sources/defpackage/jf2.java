package defpackage;

import org.telegram.tgnet.TLRPC;
public final class jf2 implements rtb {
    public final byte a;
    public final o22 b;
    public final ai1 c;

    public jf2(o22 o22Var, ai1 ai1Var, byte b) {
        this.a = b;
        this.b = o22Var;
        this.c = ai1Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        ai1 ai1Var = this.c;
        o22 o22Var = this.b;
        switch (b) {
            case 0:
                o22Var.H();
                ai1Var.a(wallPaper);
                return;
            default:
                o22Var.H();
                ai1Var.a(wallPaper);
                return;
        }
    }
}
