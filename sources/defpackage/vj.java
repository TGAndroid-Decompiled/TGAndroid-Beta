package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import org.telegram.tgnet.tl.TL_stars;
public final class vj {
    public final wj a;
    public final long b;

    public vj(long j, wj wjVar) {
        this.a = wjVar;
        this.b = j;
    }

    public static vj h(long j, wj wjVar) {
        if (wjVar == null) {
            return null;
        }
        return new vj(j * 1000000000, wjVar);
    }

    public static vj i(String str, wj wjVar) {
        try {
            BigDecimal multiply = new BigDecimal(str).multiply(BigDecimal.valueOf(1000000000L));
            if (multiply.compareTo(BigDecimal.valueOf(Long.MAX_VALUE)) > 0) {
                return null;
            }
            return j(multiply.longValue(), wjVar);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static vj j(long j, wj wjVar) {
        if (wjVar == null) {
            return null;
        }
        return new vj(j, wjVar);
    }

    public static vj k(double d, wj wjVar) {
        wj wjVar2 = wj.b;
        if (wjVar == wjVar2) {
            return new vj((long) ((d / zg7.s1(ygc.t0).l4.k.i) * 1.0E9d), wjVar2).o(2);
        }
        wj wjVar3 = wj.a;
        if (wjVar == wjVar3) {
            return new vj((long) (((d * 100000.0d) / zg7.s1(ygc.t0).l4.A3.i) * 1.0E9d), wjVar3).o(0);
        }
        return h(0L, wjVar);
    }

    public static vj m(TL_stars.StarsAmount starsAmount) {
        if (starsAmount instanceof TL_stars.TL_starsAmount) {
            return j((starsAmount.amount * 1000000000) + starsAmount.nanos, wj.a);
        }
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            return j(starsAmount.amount, wj.b);
        }
        return null;
    }

    public static vj n(TL_stars.StarsAmount starsAmount) {
        vj m = m(starsAmount);
        if (m != null) {
            return m;
        }
        return j(0L, wj.a);
    }

    public final long a() {
        return this.b / 1000000000;
    }

    public final String b() {
        BigDecimal stripTrailingZeros;
        BigDecimal divide = new BigDecimal(this.b).divide(BigDecimal.valueOf(1000000000L), MathContext.UNLIMITED);
        if (divide.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = divide.stripTrailingZeros();
        }
        return stripTrailingZeros.toPlainString();
    }

    public final double c() {
        return this.b / 1.0E9d;
    }

    public final String d() {
        StringBuilder sb = new StringBuilder(pf6.E(a(), ','));
        long j = this.b % 1000000000;
        if (j == 0) {
            return sb.toString();
        }
        sb.append('.');
        String l = Long.toString(j);
        int length = 9 - l.length();
        for (int i = 0; i < length; i++) {
            sb.append('0');
        }
        int length2 = l.length();
        while (length2 > 0 && l.charAt(length2 - 1) == '0') {
            length2--;
        }
        sb.append((CharSequence) l, 0, length2);
        return sb.toString();
    }

    public final vj e(wj wjVar) {
        if (this.a == wjVar) {
            return this;
        }
        return k(f(), wjVar);
    }

    public final boolean equals(Object obj) {
        vj vjVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof vj) && (this == (vjVar = (vj) obj) || (this.a == vjVar.a && this.b == vjVar.b))) {
            return true;
        }
        return false;
    }

    public final double f() {
        wj wjVar = this.a;
        if (wjVar == wj.a) {
            return ((c() / 1000.0d) * zg7.s1(ygc.t0).l4.A3.i) / 100.0d;
        }
        if (wjVar == wj.b) {
            return c() * zg7.s1(ygc.t0).l4.k.i;
        }
        return 0.0d;
    }

    public final String g() {
        int i = ((this.b % 1000000000) > 0L ? 1 : ((this.b % 1000000000) == 0L ? 0 : -1));
        wj wjVar = this.a;
        if (i == 0) {
            int ordinal = wjVar.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    return pf6.H(' ', "TonCount", (int) a());
                }
                return "";
            }
            return pf6.H(' ', "StarsCount", (int) a());
        }
        int ordinal2 = wjVar.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 != 1) {
                return "";
            }
            return pf6.a0(null, null, 2131743689, b());
        }
        return pf6.a0(null, null, 2131744756, b());
    }

    public final boolean l() {
        if (this.b == 0) {
            return true;
        }
        return false;
    }

    public final vj o(int i) {
        long j = 9 - i;
        if (j <= 0) {
            return this;
        }
        long j2 = 1;
        for (int i2 = 0; i2 < j; i2++) {
            j2 *= 10;
        }
        return j((this.b / j2) * j2, this.a);
    }

    public final vj p() {
        vj o = o(2);
        if (o.b == this.b) {
            return this;
        }
        long j = 1;
        for (int i = 0; i < 7; i++) {
            j *= 10;
        }
        return j(o.b + j, this.a);
    }

    public final TL_stars.StarsAmount q() {
        wj wjVar = wj.a;
        long j = this.b;
        wj wjVar2 = this.a;
        if (wjVar2 == wjVar) {
            TL_stars.TL_starsAmount tL_starsAmount = new TL_stars.TL_starsAmount();
            tL_starsAmount.amount = j / 1000000000;
            tL_starsAmount.nanos = (int) (j % 1000000000);
            return tL_starsAmount;
        } else if (wjVar2 == wj.b) {
            TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
            tL_starsTonAmount.amount = j;
            return tL_starsTonAmount;
        } else {
            return null;
        }
    }
}
