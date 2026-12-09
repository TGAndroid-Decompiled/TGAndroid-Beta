package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class li1 implements glc {
    public final byte a;
    public final hj1 b;

    public li1(hj1 hj1Var, byte b) {
        this.a = b;
        this.b = hj1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        hj1 hj1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                hj1Var.F = wallPaper;
                hj1Var.G = wallPaper;
                hj1Var.H = wallPaper;
                hj1Var.e1(false);
                hj1Var.h1(false);
                bm.g3(new mi1(hj1Var, (byte) 0), 350L);
                return;
            case 1:
                hj1Var.X0((hi1) obj);
                return;
            default:
                hj1Var.d1((TL_stories.TL_premium_boostsStatus) obj);
                return;
        }
    }
}
