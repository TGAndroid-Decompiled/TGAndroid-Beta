package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gf2 implements tvb {
    public final byte a;
    public final j22 b;
    public final oh1 c;

    public gf2(j22 j22Var, oh1 oh1Var, byte b) {
        this.a = b;
        this.b = j22Var;
        this.c = oh1Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        oh1 oh1Var = this.c;
        j22 j22Var = this.b;
        switch (b) {
            case 0:
                j22Var.d();
                oh1Var.a(wallPaper);
                return;
            default:
                j22Var.d();
                oh1Var.a(wallPaper);
                return;
        }
    }
}
