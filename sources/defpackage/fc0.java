package defpackage;

import java.util.HashMap;
public final class fc0 {
    public final cn2 a;
    public final HashMap b;

    public fc0(cn2 cn2Var, HashMap hashMap) {
        this.a = cn2Var;
        this.b = hashMap;
    }

    public final long a(i29 i29Var, long j, int i) {
        long j2;
        long u = j - this.a.u();
        gc0 gc0Var = (gc0) this.b.get(i29Var);
        long j3 = gc0Var.a;
        int i2 = i - 1;
        if (j3 > 1) {
            j2 = j3;
        } else {
            j2 = 2;
        }
        return Math.min(Math.max((long) (Math.pow(3.0d, i2) * j3 * Math.max(1.0d, 9.210340371976184d / Math.log(j2 * i2))), u), gc0Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof fc0) {
                fc0 fc0Var = (fc0) obj;
                if (this.a.equals(fc0Var.a) && this.b.equals(fc0Var.b)) {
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
