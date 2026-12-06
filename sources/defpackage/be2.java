package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class be2 implements mkc {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object g;

    public be2(sy5 sy5Var, int i, long j, long j2, gw1 gw1Var, nvb nvbVar) {
        this.e = sy5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = gw1Var;
        this.g = nvbVar;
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
                gw1 gw1Var = (gw1) obj3;
                nvb nvbVar = (nvb) obj2;
                Integer num = (Integer) obj;
                ((sy5) obj4).v();
                int intValue = num.intValue();
                long j = this.c;
                long j2 = this.d;
                if (intValue == 0) {
                    if (qh7.s1(i).p2(j, j2, null)) {
                        xv7.n(i).G(j, j2, false);
                    }
                    if (h41.a(gw1Var)) {
                        h41.z(gw1Var, 4, num.intValue(), nvbVar).j();
                        return;
                    }
                    return;
                }
                xv7.n(i).H(j, num.intValue(), j2);
                if (h41.a(gw1Var)) {
                    h41.z(gw1Var, 5, num.intValue(), nvbVar).j();
                    return;
                }
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str = (String) obj3;
                mza mzaVar = (mza) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    wz7.w(tL_starGiftUnique, fg6.a0(null, null, 2131749574, str));
                    return;
                }
                mzaVar.run();
                x4b.v(i, false).O(tL_starGiftUnique.slug);
                long j3 = this.c;
                if (j3 != 0) {
                    x4b.v(i, false).M(j3);
                    wz7.w(tL_starGiftUnique, fg6.a0(null, null, 2131749617, str, ai3.r(i, j3)));
                    return;
                }
                x4b.v(i, false).M(this.d);
                c D = c.D(i);
                String str2 = tL_starGiftUnique.gift_address;
                z55 z55Var = D.B;
                ul.r(z55Var);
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
                    ul.f3(z55Var, jArr[i2]);
                }
                wz7.w(tL_starGiftUnique, fg6.a0(null, null, 2131749618, str));
                return;
        }
    }

    public be2(TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, mza mzaVar, int i, long j, long j2) {
        this.e = tL_starGiftUnique;
        this.f = str;
        this.g = mzaVar;
        this.b = i;
        this.c = j;
        this.d = j2;
    }
}
