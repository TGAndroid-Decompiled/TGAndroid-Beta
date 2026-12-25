package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import org.telegram.tgnet.tl.TL_stars;
public final class jl {
    public final kl a;
    public final long b;

    public jl(long j, kl klVar) {
        this.a = klVar;
        this.b = j;
    }

    public static jl h(long j, kl klVar) {
        if (klVar == null) {
            return null;
        }
        return new jl(j * 1000000000, klVar);
    }

    public static jl i(String str, kl klVar) {
        try {
            BigDecimal multiply = new BigDecimal(str).multiply(BigDecimal.valueOf(1000000000L));
            if (multiply.compareTo(BigDecimal.valueOf(Long.MAX_VALUE)) > 0) {
                return null;
            }
            return j(multiply.longValue(), klVar);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static jl j(long j, kl klVar) {
        if (klVar == null) {
            return null;
        }
        return new jl(j, klVar);
    }

    public static jl k(double d, kl klVar) {
        kl klVar2 = kl.b;
        if (klVar == klVar2) {
            return new jl((long) ((d / cq7.w1(yuc.w0).r4.k.i) * 1.0E9d), klVar2).o(2);
        }
        kl klVar3 = kl.a;
        if (klVar == klVar3) {
            return new jl((long) (((d * 100000.0d) / cq7.w1(yuc.w0).r4.G3.i) * 1.0E9d), klVar3).o(0);
        }
        return h(0L, klVar);
    }

    public static jl m(TL_stars.StarsAmount starsAmount) {
        if (starsAmount instanceof TL_stars.TL_starsAmount) {
            return j((starsAmount.amount * 1000000000) + starsAmount.nanos, kl.a);
        }
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            return j(starsAmount.amount, kl.b);
        }
        return null;
    }

    public static jl n(TL_stars.StarsAmount starsAmount) {
        jl m = m(starsAmount);
        if (m != null) {
            return m;
        }
        return j(0L, kl.a);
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
        StringBuilder sb = new StringBuilder(uo6.E(a(), ','));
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

    public final jl e(kl klVar) {
        if (this.a == klVar) {
            return this;
        }
        return k(f(), klVar);
    }

    public final boolean equals(Object obj) {
        jl jlVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof jl) && (this == (jlVar = (jl) obj) || (this.a == jlVar.a && this.b == jlVar.b))) {
            return true;
        }
        return false;
    }

    public final double f() {
        kl klVar = this.a;
        if (klVar == kl.a) {
            return ((c() / 1000.0d) * cq7.w1(yuc.w0).r4.G3.i) / 100.0d;
        }
        if (klVar == kl.b) {
            return c() * cq7.w1(yuc.w0).r4.k.i;
        }
        return 0.0d;
    }

    public final String g() {
        int i = ((this.b % 1000000000) > 0L ? 1 : ((this.b % 1000000000) == 0L ? 0 : -1));
        kl klVar = this.a;
        if (i == 0) {
            int ordinal = klVar.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    return uo6.H(' ', "TonCount", (int) a());
                }
                return "";
            }
            return uo6.H(' ', "StarsCount", (int) a());
        }
        int ordinal2 = klVar.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 != 1) {
                return "";
            }
            return uo6.a0(null, null, 2131743497, b());
        }
        return uo6.a0(null, null, 2131744566, b());
    }

    public final boolean l() {
        if (this.b == 0) {
            return true;
        }
        return false;
    }

    public final jl o(int i) {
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

    public final jl p() {
        jl o = o(2);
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
        kl klVar = kl.a;
        long j = this.b;
        kl klVar2 = this.a;
        if (klVar2 == klVar) {
            TL_stars.TL_starsAmount tL_starsAmount = new TL_stars.TL_starsAmount();
            tL_starsAmount.amount = j / 1000000000;
            tL_starsAmount.nanos = (int) (j % 1000000000);
            return tL_starsAmount;
        } else if (klVar2 == kl.b) {
            TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
            tL_starsTonAmount.amount = j;
            return tL_starsTonAmount;
        } else {
            return null;
        }
    }
}
