package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ch1 implements gfc {
    public final byte a;
    public final yh1 b;

    public ch1(yh1 yh1Var, byte b) {
        this.a = b;
        this.b = yh1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yh1 yh1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                yh1Var.F = wallPaper;
                yh1Var.G = wallPaper;
                yh1Var.H = wallPaper;
                yh1Var.d1(false);
                yh1Var.g1(false);
                gl.e3(new dh1(yh1Var, (byte) 0), 350L);
                return;
            case 1:
                yh1Var.W0((yg1) obj);
                return;
            default:
                yh1Var.c1((TL_stories.TL_premium_boostsStatus) obj);
                return;
        }
    }
}
