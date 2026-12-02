package defpackage;

import java.util.List;
public final class t90 extends m13 {
    public final List a;
    public final v90 b;
    public final y03 c;
    public final d13 d;
    public final w90 e;
    public final List f;

    public t90(List list, v90 v90Var, y03 y03Var, d13 d13Var, w90 w90Var, List list2) {
        this.a = list;
        this.b = v90Var;
        this.c = y03Var;
        this.d = d13Var;
        this.e = w90Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof m13) {
                m13 m13Var = (m13) obj;
                List list = this.a;
                if (list == null) {
                    if (((t90) m13Var).a != null) {
                        return false;
                    }
                } else if (!list.equals(((t90) m13Var).a)) {
                    return false;
                }
                v90 v90Var = this.b;
                if (v90Var == null) {
                    if (((t90) m13Var).b != null) {
                        return false;
                    }
                } else if (!v90Var.equals(((t90) m13Var).b)) {
                    return false;
                }
                y03 y03Var = this.c;
                if (y03Var == null) {
                    if (((t90) m13Var).c != null) {
                        return false;
                    }
                } else if (!y03Var.equals(((t90) m13Var).c)) {
                    return false;
                }
                d13 d13Var = this.d;
                if (d13Var == null) {
                    if (((t90) m13Var).d != null) {
                        return false;
                    }
                } else if (!d13Var.equals(((t90) m13Var).d)) {
                    return false;
                }
                t90 t90Var = (t90) m13Var;
                if (this.e.equals(t90Var.e) && this.f.equals(t90Var.f)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int i = 0;
        List list = this.a;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        v90 v90Var = this.b;
        if (v90Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = v90Var.hashCode();
        }
        int i3 = (i2 ^ hashCode2) * 1000003;
        y03 y03Var = this.c;
        if (y03Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = y03Var.hashCode();
        }
        int i4 = (i3 ^ hashCode3) * 1000003;
        d13 d13Var = this.d;
        if (d13Var != null) {
            i = d13Var.hashCode();
        }
        return ((((i4 ^ i) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
