package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import org.telegram.tgnet.tl.TL_stars;
public final class ck {
    public final dk a;
    public final long b;

    public ck(long j, dk dkVar) {
        this.a = dkVar;
        this.b = j;
    }

    public static ck h(long j, dk dkVar) {
        if (dkVar == null) {
            return null;
        }
        return new ck(j * 1000000000, dkVar);
    }

    public static ck i(String str, dk dkVar) {
        try {
            BigDecimal multiply = new BigDecimal(str).multiply(BigDecimal.valueOf(1000000000L));
            if (multiply.compareTo(BigDecimal.valueOf(Long.MAX_VALUE)) > 0) {
                return null;
            }
            return j(multiply.longValue(), dkVar);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static ck j(long j, dk dkVar) {
        if (dkVar == null) {
            return null;
        }
        return new ck(j, dkVar);
    }

    public static ck k(double d, dk dkVar) {
        dk dkVar2 = dk.b;
        if (dkVar == dkVar2) {
            return new ck((long) ((d / qh7.s1(uic.t0).n4.k.i) * 1.0E9d), dkVar2).o(2);
        }
        dk dkVar3 = dk.a;
        if (dkVar == dkVar3) {
            return new ck((long) (((d * 100000.0d) / qh7.s1(uic.t0).n4.C3.i) * 1.0E9d), dkVar3).o(0);
        }
        return h(0L, dkVar);
    }

    public static ck m(TL_stars.StarsAmount starsAmount) {
        if (starsAmount instanceof TL_stars.TL_starsAmount) {
            return j((starsAmount.amount * 1000000000) + starsAmount.nanos, dk.a);
        }
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            return j(starsAmount.amount, dk.b);
        }
        return null;
    }

    public static ck n(TL_stars.StarsAmount starsAmount) {
        ck m = m(starsAmount);
        if (m != null) {
            return m;
        }
        return j(0L, dk.a);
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
        StringBuilder sb = new StringBuilder(fg6.E(a(), ','));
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

    public final ck e(dk dkVar) {
        if (this.a == dkVar) {
            return this;
        }
        return k(f(), dkVar);
    }

    public final boolean equals(Object obj) {
        ck ckVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ck) && (this == (ckVar = (ck) obj) || (this.a == ckVar.a && this.b == ckVar.b))) {
            return true;
        }
        return false;
    }

    public final double f() {
        dk dkVar = this.a;
        if (dkVar == dk.a) {
            return ((c() / 1000.0d) * qh7.s1(uic.t0).n4.C3.i) / 100.0d;
        }
        if (dkVar == dk.b) {
            return c() * qh7.s1(uic.t0).n4.k.i;
        }
        return 0.0d;
    }

    public final String g() {
        int i = ((this.b % 1000000000) > 0L ? 1 : ((this.b % 1000000000) == 0L ? 0 : -1));
        dk dkVar = this.a;
        if (i == 0) {
            int ordinal = dkVar.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    return fg6.H(' ', "TonCount", (int) a());
                }
                return "";
            }
            return fg6.H(' ', "StarsCount", (int) a());
        }
        int ordinal2 = dkVar.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 != 1) {
                return "";
            }
            return fg6.a0(null, null, 2131743645, b());
        }
        return fg6.a0(null, null, 2131744712, b());
    }

    public final boolean l() {
        if (this.b == 0) {
            return true;
        }
        return false;
    }

    public final ck o(int i) {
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

    public final ck p() {
        ck o = o(2);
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
        dk dkVar = dk.a;
        long j = this.b;
        dk dkVar2 = this.a;
        if (dkVar2 == dkVar) {
            TL_stars.TL_starsAmount tL_starsAmount = new TL_stars.TL_starsAmount();
            tL_starsAmount.amount = j / 1000000000;
            tL_starsAmount.nanos = (int) (j % 1000000000);
            return tL_starsAmount;
        } else if (dkVar2 == dk.b) {
            TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
            tL_starsTonAmount.amount = j;
            return tL_starsTonAmount;
        } else {
            return null;
        }
    }
}
