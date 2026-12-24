package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ji1 implements cqc {
    public final byte a;
    public final fj1 b;

    public ji1(fj1 fj1Var, byte b) {
        this.a = b;
        this.b = fj1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        fj1 fj1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                fj1Var.F = wallPaper;
                fj1Var.G = wallPaper;
                fj1Var.H = wallPaper;
                fj1Var.f1(false);
                fj1Var.i1(false);
                bm.h3(new ki1(fj1Var, (byte) 0), 350L);
                return;
            case 1:
                fj1Var.Y0((fi1) obj);
                return;
            default:
                fj1Var.e1((TL_stories.TL_premium_boostsStatus) obj);
                return;
        }
    }
}
