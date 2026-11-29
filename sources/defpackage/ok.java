package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import org.telegram.tgnet.tl.TL_stars;
public final class ok {
    public final pk a;
    public final long b;

    public ok(long j, pk pkVar) {
        this.a = pkVar;
        this.b = j;
    }

    public static ok h(long j, pk pkVar) {
        if (pkVar == null) {
            return null;
        }
        return new ok(j * 1000000000, pkVar);
    }

    public static ok i(String str, pk pkVar) {
        try {
            BigDecimal multiply = new BigDecimal(str).multiply(BigDecimal.valueOf(1000000000L));
            if (multiply.compareTo(BigDecimal.valueOf(Long.MAX_VALUE)) > 0) {
                return null;
            }
            return j(multiply.longValue(), pkVar);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static ok j(long j, pk pkVar) {
        if (pkVar == null) {
            return null;
        }
        return new ok(j, pkVar);
    }

    public static ok k(double d, pk pkVar) {
        pk pkVar2 = pk.b;
        if (pkVar == pkVar2) {
            return new ok((long) ((d / ye7.t1(aec.t0).m4.k.i) * 1.0E9d), pkVar2).o(2);
        }
        pk pkVar3 = pk.a;
        if (pkVar == pkVar3) {
            return new ok((long) (((d * 100000.0d) / ye7.t1(aec.t0).m4.z3.i) * 1.0E9d), pkVar3).o(0);
        }
        return h(0L, pkVar);
    }

    public static ok m(TL_stars.StarsAmount starsAmount) {
        if (starsAmount instanceof TL_stars.TL_starsAmount) {
            return j((starsAmount.amount * 1000000000) + starsAmount.nanos, pk.a);
        }
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            return j(starsAmount.amount, pk.b);
        }
        return null;
    }

    public static ok n(TL_stars.StarsAmount starsAmount) {
        ok m = m(starsAmount);
        if (m != null) {
            return m;
        }
        return j(0L, pk.a);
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
        StringBuilder sb = new StringBuilder(nd6.E(a(), ','));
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

    public final ok e(pk pkVar) {
        if (this.a == pkVar) {
            return this;
        }
        return k(f(), pkVar);
    }

    public final boolean equals(Object obj) {
        ok okVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ok) && (this == (okVar = (ok) obj) || (this.a == okVar.a && this.b == okVar.b))) {
            return true;
        }
        return false;
    }

    public final double f() {
        pk pkVar = this.a;
        if (pkVar == pk.a) {
            return ((c() / 1000.0d) * ye7.t1(aec.t0).m4.z3.i) / 100.0d;
        }
        if (pkVar == pk.b) {
            return c() * ye7.t1(aec.t0).m4.k.i;
        }
        return 0.0d;
    }

    public final String g() {
        int i = ((this.b % 1000000000) > 0L ? 1 : ((this.b % 1000000000) == 0L ? 0 : -1));
        pk pkVar = this.a;
        if (i == 0) {
            int ordinal = pkVar.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    return nd6.H(' ', "TonCount", (int) a());
                }
                return "";
            }
            return nd6.H(' ', "StarsCount", (int) a());
        }
        int ordinal2 = pkVar.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 != 1) {
                return "";
            }
            return nd6.a0(null, null, 2131743671, b());
        }
        return nd6.a0(null, null, 2131744738, b());
    }

    public final boolean l() {
        if (this.b == 0) {
            return true;
        }
        return false;
    }

    public final ok o(int i) {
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

    public final ok p() {
        ok o = o(2);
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
        pk pkVar = pk.a;
        long j = this.b;
        pk pkVar2 = this.a;
        if (pkVar2 == pkVar) {
            TL_stars.TL_starsAmount tL_starsAmount = new TL_stars.TL_starsAmount();
            tL_starsAmount.amount = j / 1000000000;
            tL_starsAmount.nanos = (int) (j % 1000000000);
            return tL_starsAmount;
        } else if (pkVar2 == pk.b) {
            TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
            tL_starsTonAmount.amount = j;
            return tL_starsTonAmount;
        } else {
            return null;
        }
    }
}
