package defpackage;

import java.util.HashMap;
public final class lb0 {
    public final wk2 a;
    public final HashMap b;

    public lb0(wk2 wk2Var, HashMap hashMap) {
        this.a = wk2Var;
        this.b = hashMap;
    }

    public final long a(dp8 dp8Var, long j, int i) {
        long j2;
        long e = j - this.a.e();
        mb0 mb0Var = (mb0) this.b.get(dp8Var);
        long j3 = mb0Var.a;
        int i2 = i - 1;
        if (j3 > 1) {
            j2 = j3;
        } else {
            j2 = 2;
        }
        return Math.min(Math.max((long) (Math.pow(3.0d, i2) * j3 * Math.max(1.0d, 9.210340371976184d / Math.log(j2 * i2))), e), mb0Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof lb0) {
                lb0 lb0Var = (lb0) obj;
                if (this.a.equals(lb0Var.a) && this.b.equals(lb0Var.b)) {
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
