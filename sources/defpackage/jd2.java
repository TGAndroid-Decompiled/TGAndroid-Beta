package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class jd2 implements vhc {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object g;

    public jd2(hx5 hx5Var, int i, long j, long j2, ov1 ov1Var, atb atbVar) {
        this.e = hx5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = ov1Var;
        this.g = atbVar;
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
                atb atbVar = (atb) obj2;
                Integer num = (Integer) obj;
                ((hx5) obj4).v();
                int intValue = num.intValue();
                long j = this.c;
                long j2 = this.d;
                if (intValue == 0) {
                    if (fg7.s1(i).p2(j, j2, null)) {
                        pt7.n(i).G(j, j2, false);
                    }
                    if (p31.a(ov1Var)) {
                        p31.z(ov1Var, 4, num.intValue(), atbVar).j();
                        return;
                    }
                    return;
                }
                pt7.n(i).H(j, num.intValue(), j2);
                if (p31.a(ov1Var)) {
                    p31.z(ov1Var, 5, num.intValue(), atbVar).j();
                    return;
                }
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str = (String) obj3;
                wwa wwaVar = (wwa) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    qx7.v(tL_starGiftUnique, ue6.a0(null, null, 2131749573, str));
                    return;
                }
                wwaVar.run();
                j2b.v(i, false).O(tL_starGiftUnique.slug);
                long j3 = this.c;
                if (j3 != 0) {
                    j2b.v(i, false).M(j3);
                    qx7.v(tL_starGiftUnique, ue6.a0(null, null, 2131749616, str, bh3.r(i, j3)));
                    return;
                }
                j2b.v(i, false).M(this.d);
                c D = c.D(i);
                String str2 = tL_starGiftUnique.gift_address;
                p45 p45Var = D.B;
                gl.r(p45Var);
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
                    gl.e3(p45Var, jArr[i2]);
                }
                qx7.v(tL_starGiftUnique, ue6.a0(null, null, 2131749617, str));
                return;
        }
    }

    public jd2(TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, wwa wwaVar, int i, long j, long j2) {
        this.e = tL_starGiftUnique;
        this.f = str;
        this.g = wwaVar;
        this.b = i;
        this.c = j;
        this.d = j2;
    }
}
