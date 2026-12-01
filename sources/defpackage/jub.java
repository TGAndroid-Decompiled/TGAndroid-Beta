package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class jub implements shc {
    public final byte a;
    public final svb b;

    public jub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                svbVar.p1 = ((Float) obj).floatValue();
                svbVar.z0.invalidate();
                svbVar.W0();
                return;
            case 1:
                svbVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                svbVar.W1 = true;
                svbVar.l1(true);
                svbVar.V1 = false;
                return;
            default:
                svbVar.X0((kh1) obj);
                return;
        }
    }
}
