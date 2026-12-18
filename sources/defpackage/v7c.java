package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class v7c implements yvc {
    public final byte a;
    public final f9c b;

    public v7c(f9c f9cVar, byte b) {
        this.a = b;
        this.b = f9cVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        f9c f9cVar = this.b;
        switch (b) {
            case 0:
                f9cVar.s1 = ((Float) obj).floatValue();
                f9cVar.C0.invalidate();
                f9cVar.f1();
                return;
            case 1:
                f9cVar.a2 = (TL_stories.TL_premium_boostsStatus) obj;
                f9cVar.Z1 = true;
                f9cVar.u1(true);
                f9cVar.Y1 = false;
                return;
            default:
                f9cVar.g1((cj1) obj);
                return;
        }
    }
}
