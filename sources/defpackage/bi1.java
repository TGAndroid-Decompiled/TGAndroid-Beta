package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class bi1 implements fkc {
    public final byte a;
    public final xi1 b;

    public bi1(xi1 xi1Var, byte b) {
        this.a = b;
        this.b = xi1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        xi1 xi1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                xi1Var.F = wallPaper;
                xi1Var.G = wallPaper;
                xi1Var.H = wallPaper;
                xi1Var.e1(false);
                xi1Var.h1(false);
                pl.f3(new ci1(xi1Var, (byte) 0), 350L);
                return;
            case 1:
                xi1Var.X0((xh1) obj);
                return;
            default:
                xi1Var.d1((TL_stories.TL_premium_boostsStatus) obj);
                return;
        }
    }
}
