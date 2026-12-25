package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class o8c implements cxc {
    public final byte a;
    public final y9c b;

    public o8c(y9c y9cVar, byte b) {
        this.a = b;
        this.b = y9cVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        y9c y9cVar = this.b;
        switch (b) {
            case 0:
                y9cVar.s1 = ((Float) obj).floatValue();
                y9cVar.C0.invalidate();
                y9cVar.f1();
                return;
            case 1:
                y9cVar.a2 = (TL_stories.TL_premium_boostsStatus) obj;
                y9cVar.Z1 = true;
                y9cVar.u1(true);
                y9cVar.Y1 = false;
                return;
            default:
                y9cVar.g1((yj1) obj);
                return;
        }
    }
}
