package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bg2 implements yyb {
    public final byte a;
    public final b32 b;
    public final ji1 c;

    public bg2(b32 b32Var, ji1 ji1Var, byte b) {
        this.a = b;
        this.b = b32Var;
        this.c = ji1Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        ji1 ji1Var = this.c;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                b32Var.d();
                ji1Var.a(wallPaper);
                return;
            default:
                b32Var.d();
                ji1Var.a(wallPaper);
                return;
        }
    }
}
