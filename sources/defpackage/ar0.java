package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class ar0 implements cxc {
    public final byte a;
    public final jr0 b;

    public ar0(jr0 jr0Var, byte b) {
        this.a = b;
        this.b = jr0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        jr0 jr0Var = this.b;
        switch (b) {
            case 0:
                jr0Var.Y = (yj1) obj;
                return;
            default:
                cn.g3(new a30(jr0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 17));
                return;
        }
    }
}
