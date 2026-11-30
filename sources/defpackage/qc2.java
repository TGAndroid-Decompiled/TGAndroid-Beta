package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class qc2 implements ngc {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object g;

    public qc2(jw5 jw5Var, int i, long j, long j2, cv1 cv1Var, trb trbVar) {
        this.e = jw5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = cv1Var;
        this.g = trbVar;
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
                cv1 cv1Var = (cv1) obj3;
                trb trbVar = (trb) obj2;
                Integer num = (Integer) obj;
                ((jw5) obj4).v();
                int intValue = num.intValue();
                long j = this.c;
                long j2 = this.d;
                if (intValue == 0) {
                    if (ef7.s1(i).p2(j, j2, null)) {
                        ls7.n(i).G(j, j2, false);
                    }
                    if (e31.a(cv1Var)) {
                        e31.z(cv1Var, 4, num.intValue(), trbVar).j();
                        return;
                    }
                    return;
                }
                ls7.n(i).H(j, num.intValue(), j2);
                if (e31.a(cv1Var)) {
                    e31.z(cv1Var, 5, num.intValue(), trbVar).j();
                    return;
                }
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str = (String) obj3;
                rva rvaVar = (rva) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    lw7.v(tL_starGiftUnique, xd6.a0(null, null, 2131749573, str));
                    return;
                }
                rvaVar.run();
                e1b.v(i, false).O(tL_starGiftUnique.slug);
                long j3 = this.c;
                if (j3 != 0) {
                    e1b.v(i, false).M(j3);
                    lw7.v(tL_starGiftUnique, xd6.a0(null, null, 2131749616, str, ig3.r(i, j3)));
                    return;
                }
                e1b.v(i, false).M(this.d);
                c D = c.D(i);
                String str2 = tL_starGiftUnique.gift_address;
                s35 s35Var = D.B;
                hl.r(s35Var);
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
                    hl.e3(s35Var, jArr[i2]);
                }
                lw7.v(tL_starGiftUnique, xd6.a0(null, null, 2131749617, str));
                return;
        }
    }

    public qc2(TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, rva rvaVar, int i, long j, long j2) {
        this.e = tL_starGiftUnique;
        this.f = str;
        this.g = rvaVar;
        this.b = i;
        this.c = j;
        this.d = j2;
    }
}
