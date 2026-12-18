package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nh2 implements e9c {
    public final byte a;
    public final d42 b;
    public final gj1 c;

    public nh2(d42 d42Var, gj1 gj1Var, byte b) {
        this.a = b;
        this.b = d42Var;
        this.c = gj1Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        gj1 gj1Var = this.c;
        d42 d42Var = this.b;
        switch (b) {
            case 0:
                d42Var.d();
                gj1Var.a(wallPaper);
                return;
            default:
                d42Var.d();
                gj1Var.a(wallPaper);
                return;
        }
    }
}
