package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class jsb implements rfc {
    public final byte a;
    public final stb b;

    public jsb(stb stbVar, byte b) {
        this.a = b;
        this.b = stbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        stb stbVar = this.b;
        switch (b) {
            case 0:
                stbVar.p1 = ((Float) obj).floatValue();
                stbVar.z0.invalidate();
                stbVar.X0();
                return;
            case 1:
                stbVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                stbVar.W1 = true;
                stbVar.m1(true);
                stbVar.V1 = false;
                return;
            default:
                stbVar.Y0((wh1) obj);
                return;
        }
    }
}
