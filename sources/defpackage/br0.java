package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class br0 implements kyc {
    public final byte a;
    public final kr0 b;

    public br0(kr0 kr0Var, byte b) {
        this.a = b;
        this.b = kr0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kr0 kr0Var = this.b;
        switch (b) {
            case 0:
                kr0Var.Y = (ak1) obj;
                return;
            default:
                cn.g3(new a30(kr0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 17));
                return;
        }
    }
}
