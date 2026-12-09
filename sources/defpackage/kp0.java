package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class kp0 implements glc {
    public final byte a;
    public final tp0 b;

    public kp0(tp0 tp0Var, byte b) {
        this.a = b;
        this.b = tp0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        tp0 tp0Var = this.b;
        switch (b) {
            case 0:
                tp0Var.V = (hi1) obj;
                return;
            default:
                bm.f3(new f40(tp0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 15));
                return;
        }
    }
}
