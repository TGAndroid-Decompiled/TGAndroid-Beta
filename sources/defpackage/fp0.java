package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class fp0 implements mkc {
    public final byte a;
    public final op0 b;

    public fp0(op0 op0Var, byte b) {
        this.a = b;
        this.b = op0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        op0 op0Var = this.b;
        switch (b) {
            case 0:
                op0Var.V = (di1) obj;
                return;
            default:
                ul.e3(new c40(op0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 14));
                return;
        }
    }
}
