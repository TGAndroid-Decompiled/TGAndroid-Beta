package defpackage;

import android.os.Build;
import j$.util.Objects;
import java.util.Set;
public final class p00 {
    public static final p00 d;
    public final int a;
    public final int b;
    public final vs5 c;

    static {
        p00 p00Var;
        if (Build.VERSION.SDK_INT >= 33) {
            ?? bs5Var = new bs5(4);
            for (int i = 1; i <= 10; i++) {
                bs5Var.c(Integer.valueOf(hic.t(i)));
            }
            p00Var = new p00(2, bs5Var.g());
        } else {
            p00Var = new p00(2, 10);
        }
        d = p00Var;
    }

    public p00(int i, Set set) {
        this.a = i;
        vs5 q = vs5.q(set);
        this.c = q;
        vfc n = q.n();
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
        if (!(obj instanceof p00)) {
            return false;
        }
        p00 p00Var = (p00) obj;
        if (this.a == p00Var.a && this.b == p00Var.b && Objects.equals(this.c, p00Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = ((this.a * 31) + this.b) * 31;
        vs5 vs5Var = this.c;
        if (vs5Var == null) {
            hashCode = 0;
        } else {
            hashCode = vs5Var.hashCode();
        }
        return i + hashCode;
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public p00(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
