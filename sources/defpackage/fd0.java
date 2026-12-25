package defpackage;

import java.util.HashMap;
public final class fd0 {
    public final do2 a;
    public final HashMap b;

    public fd0(do2 do2Var, HashMap hashMap) {
        this.a = do2Var;
        this.b = hashMap;
    }

    public final long a(v29 v29Var, long j, int i) {
        long j2;
        long u = j - this.a.u();
        gd0 gd0Var = (gd0) this.b.get(v29Var);
        long j3 = gd0Var.a;
        int i2 = i - 1;
        if (j3 > 1) {
            j2 = j3;
        } else {
            j2 = 2;
        }
        return Math.min(Math.max((long) (Math.pow(3.0d, i2) * j3 * Math.max(1.0d, 9.210340371976184d / Math.log(j2 * i2))), u), gd0Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof fd0) {
                fd0 fd0Var = (fd0) obj;
                if (this.a.equals(fd0Var.a) && this.b.equals(fd0Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.a + ", values=" + this.b + "}";
    }
}
