package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ai1 implements rfc {
    public final byte a;
    public final wi1 b;

    public ai1(wi1 wi1Var, byte b) {
        this.a = b;
        this.b = wi1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        wi1 wi1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                wi1Var.F = wallPaper;
                wi1Var.G = wallPaper;
                wi1Var.H = wallPaper;
                wi1Var.e1(false);
                wi1Var.h1(false);
                hm.d3(new bi1(wi1Var, (byte) 0), 350L);
                return;
            case 1:
                wi1Var.X0((wh1) obj);
                return;
            default:
                wi1Var.d1((TL_stories.TL_premium_boostsStatus) obj);
                return;
        }
    }
}
