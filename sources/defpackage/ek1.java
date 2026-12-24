package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ek1 implements kyc {
    public final byte a;
    public final al1 b;

    public ek1(al1 al1Var, byte b) {
        this.a = b;
        this.b = al1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        al1 al1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                al1Var.I = wallPaper;
                al1Var.J = wallPaper;
                al1Var.K = wallPaper;
                al1Var.m1(false);
                al1Var.p1(false);
                cn.h3(new fk1(al1Var, (byte) 0), 350L);
                return;
            case 1:
                al1Var.f1((ak1) obj);
                return;
            default:
                al1Var.l1((TL_stories.TL_premium_boostsStatus) obj);
                return;
        }
    }
}
