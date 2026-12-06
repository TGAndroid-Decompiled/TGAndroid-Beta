package defpackage;

import android.os.Build;
import j$.util.Objects;
import java.util.Set;
public final class v00 {
    public static final v00 d;
    public final int a;
    public final int b;
    public final kt5 c;

    static {
        v00 v00Var;
        if (Build.VERSION.SDK_INT >= 33) {
            ?? qs5Var = new qs5(4);
            for (int i = 1; i <= 10; i++) {
                qs5Var.c(Integer.valueOf(dkc.t(i)));
            }
            v00Var = new v00(2, qs5Var.g());
        } else {
            v00Var = new v00(2, 10);
        }
        d = v00Var;
    }

    public v00(int i, Set set) {
        this.a = i;
        kt5 q = kt5.q(set);
        this.c = q;
        rhc n = q.n();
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
        if (!(obj instanceof v00)) {
            return false;
        }
        v00 v00Var = (v00) obj;
        if (this.a == v00Var.a && this.b == v00Var.b && Objects.equals(this.c, v00Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = ((this.a * 31) + this.b) * 31;
        kt5 kt5Var = this.c;
        if (kt5Var == null) {
            hashCode = 0;
        } else {
            hashCode = kt5Var.hashCode();
        }
        return i + hashCode;
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public v00(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
