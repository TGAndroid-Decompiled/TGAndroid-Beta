package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import org.telegram.tgnet.tl.TL_stars;
public final class hl {
    public final il a;
    public final long b;

    public hl(long j, il ilVar) {
        this.a = ilVar;
        this.b = j;
    }

    public static hl h(long j, il ilVar) {
        if (ilVar == null) {
            return null;
        }
        return new hl(j * 1000000000, ilVar);
    }

    public static hl i(String str, il ilVar) {
        try {
            BigDecimal multiply = new BigDecimal(str).multiply(BigDecimal.valueOf(1000000000L));
            if (multiply.compareTo(BigDecimal.valueOf(Long.MAX_VALUE)) > 0) {
                return null;
            }
            return j(multiply.longValue(), ilVar);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static hl j(long j, il ilVar) {
        if (ilVar == null) {
            return null;
        }
        return new hl(j, ilVar);
    }

    public static hl k(double d, il ilVar) {
        il ilVar2 = il.b;
        if (ilVar == ilVar2) {
            return new hl((long) ((d / kq7.w1(mfe.w0).r4.k.i) * 1.0E9d), ilVar2).o(2);
        }
        il ilVar3 = il.a;
        if (ilVar == ilVar3) {
            return new hl((long) (((d * 100000.0d) / kq7.w1(mfe.w0).r4.I3.i) * 1.0E9d), ilVar3).o(0);
        }
        return h(0L, ilVar);
    }

    public static hl m(TL_stars.StarsAmount starsAmount) {
        if (starsAmount instanceof TL_stars.TL_starsAmount) {
            return j((starsAmount.amount * 1000000000) + starsAmount.nanos, il.a);
        }
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            return j(starsAmount.amount, il.b);
        }
        return null;
    }

    public static hl n(TL_stars.StarsAmount starsAmount) {
        hl m = m(starsAmount);
        if (m != null) {
            return m;
        }
        return j(0L, il.a);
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
        StringBuilder sb = new StringBuilder(qo6.E(a(), ','));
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

    public final hl e(il ilVar) {
        if (this.a == ilVar) {
            return this;
        }
        return k(f(), ilVar);
    }

    public final boolean equals(Object obj) {
        hl hlVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof hl) && (this == (hlVar = (hl) obj) || (this.a == hlVar.a && this.b == hlVar.b))) {
            return true;
        }
        return false;
    }

    public final double f() {
        il ilVar = this.a;
        if (ilVar == il.a) {
            return ((c() / 1000.0d) * kq7.w1(mfe.w0).r4.I3.i) / 100.0d;
        }
        if (ilVar == il.b) {
            return c() * kq7.w1(mfe.w0).r4.k.i;
        }
        return 0.0d;
    }

    public final String g() {
        int i = ((this.b % 1000000000) > 0L ? 1 : ((this.b % 1000000000) == 0L ? 0 : -1));
        il ilVar = this.a;
        if (i == 0) {
            int ordinal = ilVar.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    return qo6.H(' ', "TonCount", (int) a());
                }
                return "";
            }
            return qo6.H(' ', "StarsCount", (int) a());
        }
        int ordinal2 = ilVar.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 != 1) {
                return "";
            }
            return qo6.a0(null, null, 2131743497, b());
        }
        return qo6.a0(null, null, 2131744566, b());
    }

    public final boolean l() {
        if (this.b == 0) {
            return true;
        }
        return false;
    }

    public final hl o(int i) {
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

    public final hl p() {
        hl o = o(2);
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
        il ilVar = il.a;
        long j = this.b;
        il ilVar2 = this.a;
        if (ilVar2 == ilVar) {
            TL_stars.TL_starsAmount tL_starsAmount = new TL_stars.TL_starsAmount();
            tL_starsAmount.amount = j / 1000000000;
            tL_starsAmount.nanos = (int) (j % 1000000000);
            return tL_starsAmount;
        } else if (ilVar2 == il.b) {
            TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
            tL_starsTonAmount.amount = j;
            return tL_starsTonAmount;
        } else {
            return null;
        }
    }
}
