package defpackage;

import android.os.Build;
import j$.util.Objects;
import java.util.Set;
public final class g20 {
    public static final g20 d;
    public final int a;
    public final int b;
    public final j16 c;

    static {
        g20 g20Var;
        if (Build.VERSION.SDK_INT >= 33) {
            ?? q06Var = new q06(4);
            for (int i = 1; i <= 10; i++) {
                q06Var.c(Integer.valueOf(swc.v(i)));
            }
            g20Var = new g20(2, q06Var.h());
        } else {
            g20Var = new g20(2, 10);
        }
        d = g20Var;
    }

    public g20(int i, Set set) {
        this.a = i;
        j16 q = j16.q(set);
        this.c = q;
        wtc n = q.n();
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
        if (!(obj instanceof g20)) {
            return false;
        }
        g20 g20Var = (g20) obj;
        if (this.a == g20Var.a && this.b == g20Var.b && Objects.equals(this.c, g20Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = ((this.a * 31) + this.b) * 31;
        j16 j16Var = this.c;
        if (j16Var == null) {
            hashCode = 0;
        } else {
            hashCode = j16Var.hashCode();
        }
        return i + hashCode;
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public g20(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
