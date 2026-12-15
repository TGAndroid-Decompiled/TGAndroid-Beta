package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kg2 implements v0c {
    public final byte a;
    public final b32 b;
    public final mi1 c;

    public kg2(b32 b32Var, mi1 mi1Var, byte b) {
        this.a = b;
        this.b = b32Var;
        this.c = mi1Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        mi1 mi1Var = this.c;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                b32Var.d();
                mi1Var.a(wallPaper);
                return;
            default:
                b32Var.d();
                mi1Var.a(wallPaper);
                return;
        }
    }
}
