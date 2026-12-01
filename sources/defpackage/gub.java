package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class gub implements phc {
    public final byte a;
    public final pvb b;

    public gub(pvb pvbVar, byte b) {
        this.a = b;
        this.b = pvbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        pvb pvbVar = this.b;
        switch (b) {
            case 0:
                pvbVar.p1 = ((Float) obj).floatValue();
                pvbVar.z0.invalidate();
                pvbVar.W0();
                return;
            case 1:
                pvbVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                pvbVar.W1 = true;
                pvbVar.l1(true);
                pvbVar.V1 = false;
                return;
            default:
                pvbVar.X0((kh1) obj);
                return;
        }
    }
}
