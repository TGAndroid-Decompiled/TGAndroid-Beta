package defpackage;

import java.util.HashMap;
public final class ib0 {
    public final el2 a;
    public final HashMap b;

    public ib0(el2 el2Var, HashMap hashMap) {
        this.a = el2Var;
        this.b = hashMap;
    }

    public final long a(vr8 vr8Var, long j, int i) {
        long j2;
        long e = j - this.a.e();
        jb0 jb0Var = (jb0) this.b.get(vr8Var);
        long j3 = jb0Var.a;
        int i2 = i - 1;
        if (j3 > 1) {
            j2 = j3;
        } else {
            j2 = 2;
        }
        return Math.min(Math.max((long) (Math.pow(3.0d, i2) * j3 * Math.max(1.0d, 9.210340371976184d / Math.log(j2 * i2))), e), jb0Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ib0) {
                ib0 ib0Var = (ib0) obj;
                if (this.a.equals(ib0Var.a) && this.b.equals(ib0Var.b)) {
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
