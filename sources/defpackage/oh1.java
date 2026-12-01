package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class oh1 implements phc {
    public final byte a;
    public final ki1 b;

    public oh1(ki1 ki1Var, byte b) {
        this.a = b;
        this.b = ki1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ki1 ki1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                ki1Var.F = wallPaper;
                ki1Var.G = wallPaper;
                ki1Var.H = wallPaper;
                ki1Var.d1(false);
                ki1Var.g1(false);
                gl.e3(new ph1(ki1Var, (byte) 0), 350L);
                return;
            case 1:
                ki1Var.W0((kh1) obj);
                return;
            default:
                ki1Var.c1((TL_stories.TL_premium_boostsStatus) obj);
                return;
        }
    }
}
