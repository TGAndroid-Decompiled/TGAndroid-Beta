package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class mi1 implements cnc {
    public final byte a;
    public final ij1 b;

    public mi1(ij1 ij1Var, byte b) {
        this.a = b;
        this.b = ij1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ij1 ij1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                ij1Var.F = wallPaper;
                ij1Var.G = wallPaper;
                ij1Var.H = wallPaper;
                ij1Var.f1(false);
                ij1Var.i1(false);
                bm.g3(new ni1(ij1Var, (byte) 0), 350L);
                return;
            case 1:
                ij1Var.Y0((ii1) obj);
                return;
            default:
                ij1Var.e1((TL_stories.TL_premium_boostsStatus) obj);
                return;
        }
    }
}
