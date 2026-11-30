package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class etb implements ngc {
    public final byte a;
    public final nub b;

    public etb(nub nubVar, byte b) {
        this.a = b;
        this.b = nubVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        nub nubVar = this.b;
        switch (b) {
            case 0:
                nubVar.p1 = ((Float) obj).floatValue();
                nubVar.z0.invalidate();
                nubVar.W0();
                return;
            case 1:
                nubVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                nubVar.W1 = true;
                nubVar.l1(true);
                nubVar.V1 = false;
                return;
            default:
                nubVar.X0((yg1) obj);
                return;
        }
    }
}
