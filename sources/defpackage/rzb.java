package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class rzb implements cnc {
    public final byte a;
    public final a1c b;

    public rzb(a1c a1cVar, byte b) {
        this.a = b;
        this.b = a1cVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        a1c a1cVar = this.b;
        switch (b) {
            case 0:
                a1cVar.p1 = ((Float) obj).floatValue();
                a1cVar.z0.invalidate();
                a1cVar.Y0();
                return;
            case 1:
                a1cVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                a1cVar.W1 = true;
                a1cVar.n1(true);
                a1cVar.V1 = false;
                return;
            default:
                a1cVar.Z0((ii1) obj);
                return;
        }
    }
}
