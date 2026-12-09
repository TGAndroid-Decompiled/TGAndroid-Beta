package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class uxb implements glc {
    public final byte a;
    public final dzb b;

    public uxb(dzb dzbVar, byte b) {
        this.a = b;
        this.b = dzbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        dzb dzbVar = this.b;
        switch (b) {
            case 0:
                dzbVar.p1 = ((Float) obj).floatValue();
                dzbVar.z0.invalidate();
                dzbVar.X0();
                return;
            case 1:
                dzbVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                dzbVar.W1 = true;
                dzbVar.m1(true);
                dzbVar.V1 = false;
                return;
            default:
                dzbVar.Y0((hi1) obj);
                return;
        }
    }
}
