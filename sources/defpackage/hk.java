package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import org.telegram.tgnet.tl.TL_stars;
public final class hk {
    public final ik a;
    public final long b;

    public hk(long j, ik ikVar) {
        this.a = ikVar;
        this.b = j;
    }

    public static hk h(long j, ik ikVar) {
        if (ikVar == null) {
            return null;
        }
        return new hk(j * 1000000000, ikVar);
    }

    public static hk i(String str, ik ikVar) {
        try {
            BigDecimal multiply = new BigDecimal(str).multiply(BigDecimal.valueOf(1000000000L));
            if (multiply.compareTo(BigDecimal.valueOf(Long.MAX_VALUE)) > 0) {
                return null;
            }
            return j(multiply.longValue(), ikVar);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static hk j(long j, ik ikVar) {
        if (ikVar == null) {
            return null;
        }
        return new hk(j, ikVar);
    }

    public static hk k(double d, ik ikVar) {
        ik ikVar2 = ik.b;
        if (ikVar == ikVar2) {
            return new hk((long) ((d / li7.s1(djc.t0).n4.k.i) * 1.0E9d), ikVar2).o(2);
        }
        ik ikVar3 = ik.a;
        if (ikVar == ikVar3) {
            return new hk((long) (((d * 100000.0d) / li7.s1(djc.t0).n4.B3.i) * 1.0E9d), ikVar3).o(0);
        }
        return h(0L, ikVar);
    }

    public static hk m(TL_stars.StarsAmount starsAmount) {
        if (starsAmount instanceof TL_stars.TL_starsAmount) {
            return j((starsAmount.amount * 1000000000) + starsAmount.nanos, ik.a);
        }
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            return j(starsAmount.amount, ik.b);
        }
        return null;
    }

    public static hk n(TL_stars.StarsAmount starsAmount) {
        hk m = m(starsAmount);
        if (m != null) {
            return m;
        }
        return j(0L, ik.a);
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
        StringBuilder sb = new StringBuilder(jh6.E(a(), ','));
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

    public final hk e(ik ikVar) {
        if (this.a == ikVar) {
            return this;
        }
        return k(f(), ikVar);
    }

    public final boolean equals(Object obj) {
        hk hkVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof hk) && (this == (hkVar = (hk) obj) || (this.a == hkVar.a && this.b == hkVar.b))) {
            return true;
        }
        return false;
    }

    public final double f() {
        ik ikVar = this.a;
        if (ikVar == ik.a) {
            return ((c() / 1000.0d) * li7.s1(djc.t0).n4.B3.i) / 100.0d;
        }
        if (ikVar == ik.b) {
            return c() * li7.s1(djc.t0).n4.k.i;
        }
        return 0.0d;
    }

    public final String g() {
        int i = ((this.b % 1000000000) > 0L ? 1 : ((this.b % 1000000000) == 0L ? 0 : -1));
        ik ikVar = this.a;
        if (i == 0) {
            int ordinal = ikVar.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    return jh6.H(' ', "TonCount", (int) a());
                }
                return "";
            }
            return jh6.H(' ', "StarsCount", (int) a());
        }
        int ordinal2 = ikVar.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 != 1) {
                return "";
            }
            return jh6.a0(null, null, 2131743622, b());
        }
        return jh6.a0(null, null, 2131744689, b());
    }

    public final boolean l() {
        if (this.b == 0) {
            return true;
        }
        return false;
    }

    public final hk o(int i) {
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

    public final hk p() {
        hk o = o(2);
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
        ik ikVar = ik.a;
        long j = this.b;
        ik ikVar2 = this.a;
        if (ikVar2 == ikVar) {
            TL_stars.TL_starsAmount tL_starsAmount = new TL_stars.TL_starsAmount();
            tL_starsAmount.amount = j / 1000000000;
            tL_starsAmount.nanos = (int) (j % 1000000000);
            return tL_starsAmount;
        } else if (ikVar2 == ik.b) {
            TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
            tL_starsTonAmount.amount = j;
            return tL_starsTonAmount;
        } else {
            return null;
        }
    }
}
