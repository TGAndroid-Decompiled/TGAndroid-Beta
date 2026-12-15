package defpackage;

import android.os.Build;
import j$.util.Objects;
import java.util.Set;
public final class a10 {
    public static final a10 d;
    public final int a;
    public final int b;
    public final iv5 c;

    static {
        a10 a10Var;
        if (Build.VERSION.SDK_INT >= 33) {
            ?? ou5Var = new ou5(4);
            for (int i = 1; i <= 10; i++) {
                ou5Var.c(Integer.valueOf(gmc.t(i)));
            }
            a10Var = new a10(2, ou5Var.g());
        } else {
            a10Var = new a10(2, 10);
        }
        d = a10Var;
    }

    public a10(int i, Set set) {
        this.a = i;
        iv5 q = iv5.q(set);
        this.c = q;
        ujc n = q.n();
        int i2 = 0;
        while (n.hasNext()) {
            i2 = Math.max(i2, Integer.bitCount(((Integer) n.next()).intValue()));
        }
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a10)) {
            return false;
        }
        a10 a10Var = (a10) obj;
        if (this.a == a10Var.a && this.b == a10Var.b && Objects.equals(this.c, a10Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = ((this.a * 31) + this.b) * 31;
        iv5 iv5Var = this.c;
        if (iv5Var == null) {
            hashCode = 0;
        } else {
            hashCode = iv5Var.hashCode();
        }
        return i + hashCode;
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public a10(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
