package defpackage;

import java.util.HashMap;
public final class va0 {
    public final rk2 a;
    public final HashMap b;

    public va0(rk2 rk2Var, HashMap hashMap) {
        this.a = rk2Var;
        this.b = hashMap;
    }

    public final long a(gr8 gr8Var, long j, int i) {
        long j2;
        long e = j - this.a.e();
        wa0 wa0Var = (wa0) this.b.get(gr8Var);
        long j3 = wa0Var.a;
        int i2 = i - 1;
        if (j3 > 1) {
            j2 = j3;
        } else {
            j2 = 2;
        }
        return Math.min(Math.max((long) (Math.pow(3.0d, i2) * j3 * Math.max(1.0d, 9.210340371976184d / Math.log(j2 * i2))), e), wa0Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof va0) {
                va0 va0Var = (va0) obj;
                if (this.a.equals(va0Var.a) && this.b.equals(va0Var.b)) {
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
