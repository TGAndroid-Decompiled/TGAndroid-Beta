package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import org.telegram.tgnet.tl.TL_stars;
public final class uk {
    public final vk a;
    public final long b;

    public uk(long j, vk vkVar) {
        this.a = vkVar;
        this.b = j;
    }

    public static uk h(long j, vk vkVar) {
        if (vkVar == null) {
            return null;
        }
        return new uk(j * 1000000000, vkVar);
    }

    public static uk i(String str, vk vkVar) {
        try {
            BigDecimal multiply = new BigDecimal(str).multiply(BigDecimal.valueOf(1000000000L));
            if (multiply.compareTo(BigDecimal.valueOf(Long.MAX_VALUE)) > 0) {
                return null;
            }
            return j(multiply.longValue(), vkVar);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static uk j(long j, vk vkVar) {
        if (vkVar == null) {
            return null;
        }
        return new uk(j, vkVar);
    }

    public static uk k(double d, vk vkVar) {
        vk vkVar2 = vk.b;
        if (vkVar == vkVar2) {
            return new uk((long) ((d / mk7.w1(t9f.w0).r4.k.i) * 1.0E9d), vkVar2).o(2);
        }
        vk vkVar3 = vk.a;
        if (vkVar == vkVar3) {
            return new uk((long) (((d * 100000.0d) / mk7.w1(t9f.w0).r4.J3.i) * 1.0E9d), vkVar3).o(0);
        }
        return h(0L, vkVar);
    }

    public static uk m(TL_stars.StarsAmount starsAmount) {
        if (starsAmount instanceof TL_stars.TL_starsAmount) {
            return j((starsAmount.amount * 1000000000) + starsAmount.nanos, vk.a);
        }
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            return j(starsAmount.amount, vk.b);
        }
        return null;
    }

    public static uk n(TL_stars.StarsAmount starsAmount) {
        uk m = m(starsAmount);
        if (m != null) {
            return m;
        }
        return j(0L, vk.a);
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
        StringBuilder sb = new StringBuilder(fj6.E(a(), ','));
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

    public final uk e(vk vkVar) {
        if (this.a == vkVar) {
            return this;
        }
        return k(f(), vkVar);
    }

    public final boolean equals(Object obj) {
        uk ukVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof uk) && (this == (ukVar = (uk) obj) || (this.a == ukVar.a && this.b == ukVar.b))) {
            return true;
        }
        return false;
    }

    public final double f() {
        vk vkVar = this.a;
        if (vkVar == vk.a) {
            return ((c() / 1000.0d) * mk7.w1(t9f.w0).r4.J3.i) / 100.0d;
        }
        if (vkVar == vk.b) {
            return c() * mk7.w1(t9f.w0).r4.k.i;
        }
        return 0.0d;
    }

    public final String g() {
        int i = ((this.b % 1000000000) > 0L ? 1 : ((this.b % 1000000000) == 0L ? 0 : -1));
        vk vkVar = this.a;
        if (i == 0) {
            int ordinal = vkVar.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    return fj6.H(' ', "TonCount", (int) a());
                }
                return "";
            }
            return fj6.H(' ', "StarsCount", (int) a());
        }
        int ordinal2 = vkVar.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 != 1) {
                return "";
            }
            return fj6.a0(null, null, 2131743463, b());
        }
        return fj6.a0(null, null, 2131744533, b());
    }

    public final boolean l() {
        if (this.b == 0) {
            return true;
        }
        return false;
    }

    public final uk o(int i) {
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

    public final uk p() {
        uk o = o(2);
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
        vk vkVar = vk.a;
        long j = this.b;
        vk vkVar2 = this.a;
        if (vkVar2 == vkVar) {
            TL_stars.TL_starsAmount tL_starsAmount = new TL_stars.TL_starsAmount();
            tL_starsAmount.amount = j / 1000000000;
            tL_starsAmount.nanos = (int) (j % 1000000000);
            return tL_starsAmount;
        } else if (vkVar2 == vk.b) {
            TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
            tL_starsTonAmount.amount = j;
            return tL_starsTonAmount;
        } else {
            return null;
        }
    }
}
