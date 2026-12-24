package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class jp0 implements cqc {
    public final byte a;
    public final sp0 b;

    public jp0(sp0 sp0Var, byte b) {
        this.a = b;
        this.b = sp0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        sp0 sp0Var = this.b;
        switch (b) {
            case 0:
                sp0Var.V = (fi1) obj;
                return;
            default:
                bm.g3(new d40(sp0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 15));
                return;
        }
    }
}
