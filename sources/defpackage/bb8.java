package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class bb8 implements zkc {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final zu7 d;
    public final Object e;
    public final Object f;

    public bb8(zu7 zu7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = zu7Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        zu7 zu7Var = this.d;
        switch (b) {
            case 0:
                ((bc8) zu7Var).H0((boolean[]) obj4, this.b, this.c, (ya8) obj3, (k2b) obj, (u11) obj2);
                return;
            default:
                h3b h3bVar = (h3b) zu7Var;
                j15 j15Var = (j15) obj3;
                String str = (String) obj2;
                ((u11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    t1b t1bVar = h3bVar.I2;
                    if (t1bVar != null) {
                        if (j15Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        t1bVar.a(this.b, this.c, z);
                    }
                    if (j15Var != null) {
                        bm.f3(new c15(j15Var, (byte) 3));
                        h3bVar.M0 = true;
                    }
                    h3bVar.dismiss();
                    return;
                }
                return;
        }
    }
}
