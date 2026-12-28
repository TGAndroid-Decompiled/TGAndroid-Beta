package defpackage;

import java.util.HashMap;
public final class nc0 {
    public final il2 a;
    public final HashMap b;

    public nc0(il2 il2Var, HashMap hashMap) {
        this.a = il2Var;
        this.b = hashMap;
    }

    public final long a(dv8 dv8Var, long j, int i) {
        long j2;
        long f = j - this.a.f();
        oc0 oc0Var = (oc0) this.b.get(dv8Var);
        long j3 = oc0Var.a;
        int i2 = i - 1;
        if (j3 > 1) {
            j2 = j3;
        } else {
            j2 = 2;
        }
        return Math.min(Math.max((long) (Math.pow(3.0d, i2) * j3 * Math.max(1.0d, 9.210340371976184d / Math.log(j2 * i2))), f), oc0Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof nc0) {
                nc0 nc0Var = (nc0) obj;
                if (this.a.equals(nc0Var.a) && this.b.equals(nc0Var.b)) {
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
