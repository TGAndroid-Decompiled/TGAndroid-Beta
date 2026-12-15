package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class lp0 implements xmc {
    public final byte a;
    public final up0 b;

    public lp0(up0 up0Var, byte b) {
        this.a = b;
        this.b = up0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        up0 up0Var = this.b;
        switch (b) {
            case 0:
                up0Var.V = (ii1) obj;
                return;
            default:
                bm.f3(new d40(up0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 15));
                return;
        }
    }
}
