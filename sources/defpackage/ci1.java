package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ci1 implements qic {
    public final byte a;
    public final yi1 b;

    public ci1(yi1 yi1Var, byte b) {
        this.a = b;
        this.b = yi1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yi1 yi1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                yi1Var.F = wallPaper;
                yi1Var.G = wallPaper;
                yi1Var.H = wallPaper;
                yi1Var.e1(false);
                yi1Var.h1(false);
                pl.f3(new di1(yi1Var, (byte) 0), 350L);
                return;
            case 1:
                yi1Var.X0((yh1) obj);
                return;
            default:
                yi1Var.d1((TL_stories.TL_premium_boostsStatus) obj);
                return;
        }
    }
}
