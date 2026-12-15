package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class gzb implements qmc {
    public final byte a;
    public final p0c b;

    public gzb(p0c p0cVar, byte b) {
        this.a = b;
        this.b = p0cVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        p0c p0cVar = this.b;
        switch (b) {
            case 0:
                p0cVar.p1 = ((Float) obj).floatValue();
                p0cVar.z0.invalidate();
                p0cVar.Y0();
                return;
            case 1:
                p0cVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                p0cVar.W1 = true;
                p0cVar.n1(true);
                p0cVar.V1 = false;
                return;
            default:
                p0cVar.Z0((ii1) obj);
                return;
        }
    }
}
