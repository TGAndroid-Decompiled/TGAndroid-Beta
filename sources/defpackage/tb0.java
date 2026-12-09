package defpackage;

import java.util.HashMap;
public final class tb0 {
    public final nl2 a;
    public final HashMap b;

    public tb0(nl2 nl2Var, HashMap hashMap) {
        this.a = nl2Var;
        this.b = hashMap;
    }

    public final long a(su8 su8Var, long j, int i) {
        long j2;
        long d = j - this.a.d();
        ub0 ub0Var = (ub0) this.b.get(su8Var);
        long j3 = ub0Var.a;
        int i2 = i - 1;
        if (j3 > 1) {
            j2 = j3;
        } else {
            j2 = 2;
        }
        return Math.min(Math.max((long) (Math.pow(3.0d, i2) * j3 * Math.max(1.0d, 9.210340371976184d / Math.log(j2 * i2))), d), ub0Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof tb0) {
                tb0 tb0Var = (tb0) obj;
                if (this.a.equals(tb0Var.a) && this.b.equals(tb0Var.b)) {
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
