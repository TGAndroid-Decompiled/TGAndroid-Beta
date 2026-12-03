package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class g88 implements iic {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final zr7 d;
    public final Object e;
    public final Object f;

    public g88(zr7 zr7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = zr7Var;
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
        zr7 zr7Var = this.d;
        switch (b) {
            case 0:
                ((g98) zr7Var).H0((boolean[]) obj4, this.b, this.c, (d88) obj3, (sza) obj, (j11) obj2);
                return;
            default:
                p0b p0bVar = (p0b) zr7Var;
                pz4 pz4Var = (pz4) obj3;
                String str = (String) obj2;
                ((j11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    bza bzaVar = p0bVar.I2;
                    if (bzaVar != null) {
                        if (pz4Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        bzaVar.b(this.b, this.c, z);
                    }
                    if (pz4Var != null) {
                        ol.d3(new iz4(pz4Var, (byte) 3));
                        p0bVar.M0 = true;
                    }
                    p0bVar.dismiss();
                    return;
                }
                return;
        }
    }
}
