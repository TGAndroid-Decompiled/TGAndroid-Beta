package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kg2 implements j3c {
    public final byte a;
    public final u22 b;
    public final ji1 c;

    public kg2(u22 u22Var, ji1 ji1Var, byte b) {
        this.a = b;
        this.b = u22Var;
        this.c = ji1Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        ji1 ji1Var = this.c;
        u22 u22Var = this.b;
        switch (b) {
            case 0:
                u22Var.d();
                ji1Var.a(wallPaper);
                return;
            default:
                u22Var.d();
                ji1Var.a(wallPaper);
                return;
        }
    }
}
