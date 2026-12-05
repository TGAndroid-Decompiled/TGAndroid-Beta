package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class swb implements fkc {
    public final byte a;
    public final cyb b;

    public swb(cyb cybVar, byte b) {
        this.a = b;
        this.b = cybVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        cyb cybVar = this.b;
        switch (b) {
            case 0:
                cybVar.p1 = ((Float) obj).floatValue();
                cybVar.z0.invalidate();
                cybVar.X0();
                return;
            case 1:
                cybVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                cybVar.W1 = true;
                cybVar.m1(true);
                cybVar.V1 = false;
                return;
            default:
                cybVar.Y0((xh1) obj);
                return;
        }
    }
}
