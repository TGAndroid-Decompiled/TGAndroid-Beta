package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class no0 implements shc {
    public final byte a;
    public final wo0 b;

    public no0(wo0 wo0Var, byte b) {
        this.a = b;
        this.b = wo0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        wo0 wo0Var = this.b;
        switch (b) {
            case 0:
                wo0Var.V = (kh1) obj;
                return;
            default:
                gl.d3(new j30(wo0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 14));
                return;
        }
    }
}
