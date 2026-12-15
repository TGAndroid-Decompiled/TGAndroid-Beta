package defpackage;

import java.util.HashMap;
public final class ub0 {
    public final zl2 a;
    public final HashMap b;

    public ub0(zl2 zl2Var, HashMap hashMap) {
        this.a = zl2Var;
        this.b = hashMap;
    }

    public final long a(mv8 mv8Var, long j, int i) {
        long j2;
        long c = j - this.a.c();
        vb0 vb0Var = (vb0) this.b.get(mv8Var);
        long j3 = vb0Var.a;
        int i2 = i - 1;
        if (j3 > 1) {
            j2 = j3;
        } else {
            j2 = 2;
        }
        return Math.min(Math.max((long) (Math.pow(3.0d, i2) * j3 * Math.max(1.0d, 9.210340371976184d / Math.log(j2 * i2))), c), vb0Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ub0) {
                ub0 ub0Var = (ub0) obj;
                if (this.a.equals(ub0Var.a) && this.b.equals(ub0Var.b)) {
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
