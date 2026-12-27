package defpackage;

import org.telegram.tgnet.TLRPC;
public final class hi2 implements iud {
    public final byte a;
    public final t42 b;
    public final yj1 c;

    public hi2(t42 t42Var, yj1 yj1Var, byte b) {
        this.a = b;
        this.b = t42Var;
        this.c = yj1Var;
    }

    @Override
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        yj1 yj1Var = this.c;
        t42 t42Var = this.b;
        switch (b) {
            case 0:
                t42Var.d();
                yj1Var.a(wallPaper);
                return;
            default:
                t42Var.d();
                yj1Var.a(wallPaper);
                return;
        }
    }
}
