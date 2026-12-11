package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class qxb implements xkc {
    public final byte a;
    public final zyb b;

    public qxb(zyb zybVar, byte b) {
        this.a = b;
        this.b = zybVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zyb zybVar = this.b;
        switch (b) {
            case 0:
                zybVar.p1 = ((Float) obj).floatValue();
                zybVar.z0.invalidate();
                zybVar.Y0();
                return;
            case 1:
                zybVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                zybVar.W1 = true;
                zybVar.n1(true);
                zybVar.V1 = false;
                return;
            default:
                zybVar.Z0((fi1) obj);
                return;
        }
    }
}
