package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class nzb implements xmc {
    public final byte a;
    public final w0c b;

    public nzb(w0c w0cVar, byte b) {
        this.a = b;
        this.b = w0cVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        w0c w0cVar = this.b;
        switch (b) {
            case 0:
                w0cVar.p1 = ((Float) obj).floatValue();
                w0cVar.z0.invalidate();
                w0cVar.Y0();
                return;
            case 1:
                w0cVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                w0cVar.W1 = true;
                w0cVar.n1(true);
                w0cVar.V1 = false;
                return;
            default:
                w0cVar.Z0((ii1) obj);
                return;
        }
    }
}
