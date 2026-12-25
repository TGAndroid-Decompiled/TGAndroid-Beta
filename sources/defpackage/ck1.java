package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ck1 implements cxc {
    public final byte a;
    public final yk1 b;

    public ck1(yk1 yk1Var, byte b) {
        this.a = b;
        this.b = yk1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yk1 yk1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                yk1Var.I = wallPaper;
                yk1Var.J = wallPaper;
                yk1Var.K = wallPaper;
                yk1Var.m1(false);
                yk1Var.p1(false);
                cn.h3(new dk1(yk1Var, (byte) 0), 350L);
                return;
            case 1:
                yk1Var.f1((yj1) obj);
                return;
            default:
                yk1Var.l1((TL_stories.TL_premium_boostsStatus) obj);
                return;
        }
    }
}
