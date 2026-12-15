package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import org.telegram.tgnet.tl.TL_stars;
public final class ik {
    public final jk a;
    public final long b;

    public ik(long j, jk jkVar) {
        this.a = jkVar;
        this.b = j;
    }

    public static ik h(long j, jk jkVar) {
        if (jkVar == null) {
            return null;
        }
        return new ik(j * 1000000000, jkVar);
    }

    public static ik i(String str, jk jkVar) {
        try {
            BigDecimal multiply = new BigDecimal(str).multiply(BigDecimal.valueOf(1000000000L));
            if (multiply.compareTo(BigDecimal.valueOf(Long.MAX_VALUE)) > 0) {
                return null;
            }
            return j(multiply.longValue(), jkVar);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static ik j(long j, jk jkVar) {
        if (jkVar == null) {
            return null;
        }
        return new ik(j, jkVar);
    }

    public static ik k(double d, jk jkVar) {
        jk jkVar2 = jk.b;
        if (jkVar == jkVar2) {
            return new ik((long) ((d / ij7.s1(wkc.t0).n4.k.i) * 1.0E9d), jkVar2).o(2);
        }
        jk jkVar3 = jk.a;
        if (jkVar == jkVar3) {
            return new ik((long) (((d * 100000.0d) / ij7.s1(wkc.t0).n4.A3.i) * 1.0E9d), jkVar3).o(0);
        }
        return h(0L, jkVar);
    }

    public static ik m(TL_stars.StarsAmount starsAmount) {
        if (starsAmount instanceof TL_stars.TL_starsAmount) {
            return j((starsAmount.amount * 1000000000) + starsAmount.nanos, jk.a);
        }
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            return j(starsAmount.amount, jk.b);
        }
        return null;
    }

    public static ik n(TL_stars.StarsAmount starsAmount) {
        ik m = m(starsAmount);
        if (m != null) {
            return m;
        }
        return j(0L, jk.a);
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
        StringBuilder sb = new StringBuilder(fi6.E(a(), ','));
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

    public final ik e(jk jkVar) {
        if (this.a == jkVar) {
            return this;
        }
        return k(f(), jkVar);
    }

    public final boolean equals(Object obj) {
        ik ikVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ik) && (this == (ikVar = (ik) obj) || (this.a == ikVar.a && this.b == ikVar.b))) {
            return true;
        }
        return false;
    }

    public final double f() {
        jk jkVar = this.a;
        if (jkVar == jk.a) {
            return ((c() / 1000.0d) * ij7.s1(wkc.t0).n4.A3.i) / 100.0d;
        }
        if (jkVar == jk.b) {
            return c() * ij7.s1(wkc.t0).n4.k.i;
        }
        return 0.0d;
    }

    public final String g() {
        int i = ((this.b % 1000000000) > 0L ? 1 : ((this.b % 1000000000) == 0L ? 0 : -1));
        jk jkVar = this.a;
        if (i == 0) {
            int ordinal = jkVar.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    return fi6.H(' ', "TonCount", (int) a());
                }
                return "";
            }
            return fi6.H(' ', "StarsCount", (int) a());
        }
        int ordinal2 = jkVar.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 != 1) {
                return "";
            }
            return fi6.a0(null, null, 2131743606, b());
        }
        return fi6.a0(null, null, 2131744673, b());
    }

    public final boolean l() {
        if (this.b == 0) {
            return true;
        }
        return false;
    }

    public final ik o(int i) {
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

    public final ik p() {
        ik o = o(2);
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
        jk jkVar = jk.a;
        long j = this.b;
        jk jkVar2 = this.a;
        if (jkVar2 == jkVar) {
            TL_stars.TL_starsAmount tL_starsAmount = new TL_stars.TL_starsAmount();
            tL_starsAmount.amount = j / 1000000000;
            tL_starsAmount.nanos = (int) (j % 1000000000);
            return tL_starsAmount;
        } else if (jkVar2 == jk.b) {
            TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
            tL_starsTonAmount.amount = j;
            return tL_starsTonAmount;
        } else {
            return null;
        }
    }
}
