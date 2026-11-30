package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class pc2 implements gfc {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object g;

    public pc2(gv5 gv5Var, int i, long j, long j2, cv1 cv1Var, kqb kqbVar) {
        this.e = gv5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = cv1Var;
        this.g = kqbVar;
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
                kqb kqbVar = (kqb) obj2;
                Integer num = (Integer) obj;
                ((gv5) obj4).v();
                int intValue = num.intValue();
                long j = this.c;
                long j2 = this.d;
                if (intValue == 0) {
                    if (ce7.s1(i).p2(j, j2, null)) {
                        dr7.n(i).G(j, j2, false);
                    }
                    if (e31.a(cv1Var)) {
                        e31.z(cv1Var, 4, num.intValue(), kqbVar).j();
                        return;
                    }
                    return;
                }
                dr7.n(i).H(j, num.intValue(), j2);
                if (e31.a(cv1Var)) {
                    e31.z(cv1Var, 5, num.intValue(), kqbVar).j();
                    return;
                }
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str = (String) obj3;
                jua juaVar = (jua) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    ev7.v(tL_starGiftUnique, sc6.a0(null, null, 2131749573, str));
                    return;
                }
                juaVar.run();
                wza.v(i, false).O(tL_starGiftUnique.slug);
                long j3 = this.c;
                if (j3 != 0) {
                    wza.v(i, false).M(j3);
                    ev7.v(tL_starGiftUnique, sc6.a0(null, null, 2131749616, str, fg3.r(i, j3)));
                    return;
                }
                wza.v(i, false).M(this.d);
                c C = c.C(i);
                String str2 = tL_starGiftUnique.gift_address;
                x25 x25Var = C.B;
                gl.r(x25Var);
                C.y = str2;
                C.z = null;
                C.A = 0;
                C.A().d();
                C.G().g();
                C.J();
                int i2 = C.A;
                long[] jArr = c.U;
                if (i2 < 7) {
                    C.A = i2 + 1;
                    gl.e3(x25Var, jArr[i2]);
                }
                ev7.v(tL_starGiftUnique, sc6.a0(null, null, 2131749617, str));
                return;
        }
    }

    public pc2(TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, jua juaVar, int i, long j, long j2) {
        this.e = tL_starGiftUnique;
        this.f = str;
        this.g = juaVar;
        this.b = i;
        this.c = j;
        this.d = j2;
    }
}
