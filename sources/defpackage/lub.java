package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class lub implements vhc {
    public final byte a;
    public final uvb b;

    public lub(uvb uvbVar, byte b) {
        this.a = b;
        this.b = uvbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        uvb uvbVar = this.b;
        switch (b) {
            case 0:
                uvbVar.p1 = ((Float) obj).floatValue();
                uvbVar.z0.invalidate();
                uvbVar.X0();
                return;
            case 1:
                uvbVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                uvbVar.W1 = true;
                uvbVar.m1(true);
                uvbVar.V1 = false;
                return;
            default:
                uvbVar.Y0((kh1) obj);
                return;
        }
    }
}
