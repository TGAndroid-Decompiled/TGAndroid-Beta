package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cg2 implements czb {
    public final byte a;
    public final f32 b;
    public final li1 c;

    public cg2(f32 f32Var, li1 li1Var, byte b) {
        this.a = b;
        this.b = f32Var;
        this.c = li1Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        li1 li1Var = this.c;
        f32 f32Var = this.b;
        switch (b) {
            case 0:
                f32Var.d();
                li1Var.a(wallPaper);
                return;
            default:
                f32Var.d();
                li1Var.a(wallPaper);
                return;
        }
    }
}
