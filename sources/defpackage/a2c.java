package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class a2c implements cqc {
    public final byte a;
    public final k3c b;

    public a2c(k3c k3cVar, byte b) {
        this.a = b;
        this.b = k3cVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        k3c k3cVar = this.b;
        switch (b) {
            case 0:
                k3cVar.p1 = ((Float) obj).floatValue();
                k3cVar.z0.invalidate();
                k3cVar.Y0();
                return;
            case 1:
                k3cVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                k3cVar.W1 = true;
                k3cVar.n1(true);
                k3cVar.V1 = false;
                return;
            default:
                k3cVar.Z0((fi1) obj);
                return;
        }
    }
}
