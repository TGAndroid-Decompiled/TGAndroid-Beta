package defpackage;

import java.util.HashMap;
public final class ob0 {
    public final jl2 a;
    public final HashMap b;

    public ob0(jl2 jl2Var, HashMap hashMap) {
        this.a = jl2Var;
        this.b = hashMap;
    }

    public final long a(mt8 mt8Var, long j, int i) {
        long j2;
        long d = j - this.a.d();
        pb0 pb0Var = (pb0) this.b.get(mt8Var);
        long j3 = pb0Var.a;
        int i2 = i - 1;
        if (j3 > 1) {
            j2 = j3;
        } else {
            j2 = 2;
        }
        return Math.min(Math.max((long) (Math.pow(3.0d, i2) * j3 * Math.max(1.0d, 9.210340371976184d / Math.log(j2 * i2))), d), pb0Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ob0) {
                ob0 ob0Var = (ob0) obj;
                if (this.a.equals(ob0Var.a) && this.b.equals(ob0Var.b)) {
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
