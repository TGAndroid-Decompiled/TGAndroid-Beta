package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class gj1 implements yvc {
    public final byte a;
    public final ck1 b;

    public gj1(ck1 ck1Var, byte b) {
        this.a = b;
        this.b = ck1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ck1 ck1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                ck1Var.I = wallPaper;
                ck1Var.J = wallPaper;
                ck1Var.K = wallPaper;
                ck1Var.m1(false);
                ck1Var.p1(false);
                cm.g3(new hj1(ck1Var, (byte) 0), 350L);
                return;
            case 1:
                ck1Var.f1((cj1) obj);
                return;
            default:
                ck1Var.l1((TL_stories.TL_premium_boostsStatus) obj);
                return;
        }
    }
}
