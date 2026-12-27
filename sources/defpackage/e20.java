package defpackage;

import android.os.Build;
import j$.util.Objects;
import java.util.Set;
public final class e20 {
    public static final e20 d;
    public final int a;
    public final int b;
    public final f16 c;

    static {
        e20 e20Var;
        if (Build.VERSION.SDK_INT >= 33) {
            ?? m06Var = new m06(4);
            for (int i = 1; i <= 10; i++) {
                m06Var.c(Integer.valueOf(ghe.v(i)));
            }
            e20Var = new e20(2, m06Var.h());
        } else {
            e20Var = new e20(2, 10);
        }
        d = e20Var;
    }

    public e20(int i, Set set) {
        this.a = i;
        f16 q = f16.q(set);
        this.c = q;
        jee n = q.n();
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
        if (!(obj instanceof e20)) {
            return false;
        }
        e20 e20Var = (e20) obj;
        if (this.a == e20Var.a && this.b == e20Var.b && Objects.equals(this.c, e20Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = ((this.a * 31) + this.b) * 31;
        f16 f16Var = this.c;
        if (f16Var == null) {
            hashCode = 0;
        } else {
            hashCode = f16Var.hashCode();
        }
        return i + hashCode;
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public e20(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
