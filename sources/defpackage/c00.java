package defpackage;

import android.os.Build;
import j$.util.Objects;
import java.util.Set;
public final class c00 {
    public static final c00 d;
    public final int a;
    public final int b;
    public final as5 c;

    static {
        c00 c00Var;
        if (Build.VERSION.SDK_INT >= 33) {
            ?? gr5Var = new gr5(4);
            for (int i = 1; i <= 10; i++) {
                gr5Var.c(Integer.valueOf(mhc.t(i)));
            }
            c00Var = new c00(2, gr5Var.g());
        } else {
            c00Var = new c00(2, 10);
        }
        d = c00Var;
    }

    public c00(int i, Set set) {
        this.a = i;
        as5 q = as5.q(set);
        this.c = q;
        afc n = q.n();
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
        if (!(obj instanceof c00)) {
            return false;
        }
        c00 c00Var = (c00) obj;
        if (this.a == c00Var.a && this.b == c00Var.b && Objects.equals(this.c, c00Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = ((this.a * 31) + this.b) * 31;
        as5 as5Var = this.c;
        if (as5Var == null) {
            hashCode = 0;
        } else {
            hashCode = as5Var.hashCode();
        }
        return i + hashCode;
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public c00(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
