package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class r78 implements ohc {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final kr7 d;
    public final Object e;
    public final Object f;

    public r78(kr7 kr7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = kr7Var;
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
        kr7 kr7Var = this.d;
        switch (b) {
            case 0:
                ((r88) kr7Var).H0((boolean[]) obj4, this.b, this.c, (o78) obj3, (aza) obj, (x01) obj2);
                return;
            default:
                xza xzaVar = (xza) kr7Var;
                vy4 vy4Var = (vy4) obj3;
                String str = (String) obj2;
                ((x01) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    jya jyaVar = xzaVar.I2;
                    if (jyaVar != null) {
                        if (vy4Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        jyaVar.b(this.b, this.c, z);
                    }
                    if (vy4Var != null) {
                        gl.d3(new oy4(vy4Var, (byte) 3));
                        xzaVar.M0 = true;
                    }
                    xzaVar.dismiss();
                    return;
                }
                return;
        }
    }
}
