package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class hi1 implements mkc {
    public final byte a;
    public final dj1 b;

    public hi1(dj1 dj1Var, byte b) {
        this.a = b;
        this.b = dj1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        dj1 dj1Var = this.b;
        switch (b) {
            case 0:
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj;
                dj1Var.F = wallPaper;
                dj1Var.G = wallPaper;
                dj1Var.H = wallPaper;
                dj1Var.e1(false);
                dj1Var.h1(false);
                ul.f3(new ii1(dj1Var, (byte) 0), 350L);
                return;
            case 1:
                dj1Var.X0((di1) obj);
                return;
            default:
                dj1Var.d1((TL_stories.TL_premium_boostsStatus) obj);
                return;
        }
    }
}
