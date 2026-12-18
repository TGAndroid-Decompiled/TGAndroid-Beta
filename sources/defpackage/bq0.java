package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class bq0 implements yvc {
    public final byte a;
    public final kq0 b;

    public bq0(kq0 kq0Var, byte b) {
        this.a = b;
        this.b = kq0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kq0 kq0Var = this.b;
        switch (b) {
            case 0:
                kq0Var.Y = (cj1) obj;
                return;
            default:
                cm.f3(new n40(kq0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 16));
                return;
        }
    }
}
