package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class q78 implements lhc {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final jr7 d;
    public final Object e;
    public final Object f;

    public q78(jr7 jr7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = jr7Var;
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
        jr7 jr7Var = this.d;
        switch (b) {
            case 0:
                ((q88) jr7Var).G0((boolean[]) obj4, this.b, this.c, (n78) obj3, (zya) obj, (x01) obj2);
                return;
            default:
                wza wzaVar = (wza) jr7Var;
                wy4 wy4Var = (wy4) obj3;
                String str = (String) obj2;
                ((x01) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    iya iyaVar = wzaVar.I2;
                    if (iyaVar != null) {
                        if (wy4Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        iyaVar.a(this.b, this.c, z);
                    }
                    if (wy4Var != null) {
                        gl.d3(new py4(wy4Var, (byte) 3));
                        wzaVar.M0 = true;
                    }
                    wzaVar.dismiss();
                    return;
                }
                return;
        }
    }
}
