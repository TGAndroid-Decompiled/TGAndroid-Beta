package defpackage;

import org.telegram.tgnet.TLRPC;
public final class uf2 implements lwb {
    public final byte a;
    public final x22 b;
    public final ci1 c;

    public uf2(x22 x22Var, ci1 ci1Var, byte b) {
        this.a = b;
        this.b = x22Var;
        this.c = ci1Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        ci1 ci1Var = this.c;
        x22 x22Var = this.b;
        switch (b) {
            case 0:
                x22Var.d();
                ci1Var.a(wallPaper);
                return;
            default:
                x22Var.d();
                ci1Var.a(wallPaper);
                return;
        }
    }
}
