package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class jd2 implements shc {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object g;

    public jd2(ix5 ix5Var, int i, long j, long j2, ov1 ov1Var, ysb ysbVar) {
        this.e = ix5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = ov1Var;
        this.g = ysbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.b;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                ov1 ov1Var = (ov1) obj3;
                ysb ysbVar = (ysb) obj2;
                Integer num = (Integer) obj;
                ((ix5) obj4).v();
                int intValue = num.intValue();
                long j = this.c;
                long j2 = this.d;
                if (intValue == 0) {
                    if (fg7.s1(i).p2(j, j2, null)) {
                        ot7.n(i).G(j, j2, false);
                    }
                    if (p31.a(ov1Var)) {
                        p31.z(ov1Var, 4, num.intValue(), ysbVar).j();
                        return;
                    }
                    return;
                }
                ot7.n(i).H(j, num.intValue(), j2);
                if (p31.a(ov1Var)) {
                    p31.z(ov1Var, 5, num.intValue(), ysbVar).j();
                    return;
                }
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str = (String) obj3;
                vwa vwaVar = (vwa) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    px7.v(tL_starGiftUnique, ve6.a0(null, null, 2131749573, str));
                    return;
                }
                vwaVar.run();
                i2b.v(i, false).O(tL_starGiftUnique.slug);
                long j3 = this.c;
                if (j3 != 0) {
                    i2b.v(i, false).M(j3);
                    px7.v(tL_starGiftUnique, ve6.a0(null, null, 2131749616, str, bh3.r(i, j3)));
                    return;
                }
                i2b.v(i, false).M(this.d);
                c D = c.D(i);
                String str2 = tL_starGiftUnique.gift_address;
                q45 q45Var = D.B;
                gl.r(q45Var);
                D.y = str2;
                D.z = null;
                D.A = 0;
                D.B().d();
                D.H().h();
                D.M();
                int i2 = D.A;
                long[] jArr = c.U;
                if (i2 < 7) {
                    D.A = i2 + 1;
                    gl.e3(q45Var, jArr[i2]);
                }
                px7.v(tL_starGiftUnique, ve6.a0(null, null, 2131749617, str));
                return;
        }
    }

    public jd2(TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, vwa vwaVar, int i, long j, long j2) {
        this.e = tL_starGiftUnique;
        this.f = str;
        this.g = vwaVar;
        this.b = i;
        this.c = j;
        this.d = j2;
    }
}
