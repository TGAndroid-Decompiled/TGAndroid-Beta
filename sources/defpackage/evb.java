package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class evb implements qic {
    public final byte a;
    public final nwb b;

    public evb(nwb nwbVar, byte b) {
        this.a = b;
        this.b = nwbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        nwb nwbVar = this.b;
        switch (b) {
            case 0:
                nwbVar.p1 = ((Float) obj).floatValue();
                nwbVar.z0.invalidate();
                nwbVar.X0();
                return;
            case 1:
                nwbVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                nwbVar.W1 = true;
                nwbVar.m1(true);
                nwbVar.V1 = false;
                return;
            default:
                nwbVar.Y0((xh1) obj);
                return;
        }
    }
}
