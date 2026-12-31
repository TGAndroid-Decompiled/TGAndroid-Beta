package defpackage;

import java.util.HashMap;
public final class ic0 {
    public final wj2 a;
    public final HashMap b;

    public ic0(wj2 wj2Var, HashMap hashMap) {
        this.a = wj2Var;
        this.b = hashMap;
    }

    public final long a(xr8 xr8Var, long j, int i) {
        long j2;
        long a = j - this.a.a();
        jc0 jc0Var = (jc0) this.b.get(xr8Var);
        long j3 = jc0Var.a;
        int i2 = i - 1;
        if (j3 > 1) {
            j2 = j3;
        } else {
            j2 = 2;
        }
        return Math.min(Math.max((long) (Math.pow(3.0d, i2) * j3 * Math.max(1.0d, 9.210340371976184d / Math.log(j2 * i2))), a), jc0Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ic0) {
                ic0 ic0Var = (ic0) obj;
                if (this.a.equals(ic0Var.a) && this.b.equals(ic0Var.b)) {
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
