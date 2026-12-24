package defpackage;

import android.os.Build;
import j$.util.Objects;
import java.util.Set;
public final class b10 {
    public static final b10 d;
    public final int a;
    public final int b;
    public final xv5 c;

    static {
        b10 b10Var;
        if (Build.VERSION.SDK_INT >= 33) {
            ?? dv5Var = new dv5(4);
            for (int i = 1; i <= 10; i++) {
                dv5Var.c(Integer.valueOf(spc.t(i)));
            }
            b10Var = new b10(2, dv5Var.g());
        } else {
            b10Var = new b10(2, 10);
        }
        d = b10Var;
    }

    public b10(int i, Set set) {
        this.a = i;
        xv5 q = xv5.q(set);
        this.c = q;
        xmc n = q.n();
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
        if (!(obj instanceof b10)) {
            return false;
        }
        b10 b10Var = (b10) obj;
        if (this.a == b10Var.a && this.b == b10Var.b && Objects.equals(this.c, b10Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = ((this.a * 31) + this.b) * 31;
        xv5 xv5Var = this.c;
        if (xv5Var == null) {
            hashCode = 0;
        } else {
            hashCode = xv5Var.hashCode();
        }
        return i + hashCode;
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public b10(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
