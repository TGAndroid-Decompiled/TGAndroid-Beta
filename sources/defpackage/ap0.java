package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class ap0 implements fkc {
    public final byte a;
    public final jp0 b;

    public ap0(jp0 jp0Var, byte b) {
        this.a = b;
        this.b = jp0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        jp0 jp0Var = this.b;
        switch (b) {
            case 0:
                jp0Var.V = (xh1) obj;
                return;
            default:
                pl.e3(new x30(jp0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 14));
                return;
        }
    }
}
