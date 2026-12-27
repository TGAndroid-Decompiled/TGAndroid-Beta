package defpackage;

import java.util.HashMap;
public final class dd0 {
    public final xn2 a;
    public final HashMap b;

    public dd0(xn2 xn2Var, HashMap hashMap) {
        this.a = xn2Var;
        this.b = hashMap;
    }

    public final long a(q39 q39Var, long j, int i) {
        long j2;
        long t = j - this.a.t();
        ed0 ed0Var = (ed0) this.b.get(q39Var);
        long j3 = ed0Var.a;
        int i2 = i - 1;
        if (j3 > 1) {
            j2 = j3;
        } else {
            j2 = 2;
        }
        return Math.min(Math.max((long) (Math.pow(3.0d, i2) * j3 * Math.max(1.0d, 9.210340371976184d / Math.log(j2 * i2))), t), ed0Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof dd0) {
                dd0 dd0Var = (dd0) obj;
                if (this.a.equals(dd0Var.a) && this.b.equals(dd0Var.b)) {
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
