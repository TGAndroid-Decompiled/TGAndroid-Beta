package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class pzb implements zmc {
    public final byte a;
    public final y0c b;

    public pzb(y0c y0cVar, byte b) {
        this.a = b;
        this.b = y0cVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        y0c y0cVar = this.b;
        switch (b) {
            case 0:
                y0cVar.p1 = ((Float) obj).floatValue();
                y0cVar.z0.invalidate();
                y0cVar.Y0();
                return;
            case 1:
                y0cVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                y0cVar.W1 = true;
                y0cVar.n1(true);
                y0cVar.V1 = false;
                return;
            default:
                y0cVar.Z0((ii1) obj);
                return;
        }
    }
}
