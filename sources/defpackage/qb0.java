package defpackage;

import java.util.List;
public final class qb0 extends m43 {
    public final List a;
    public final sb0 b;
    public final y33 c;
    public final d43 d;
    public final tb0 e;
    public final List f;

    public qb0(List list, sb0 sb0Var, y33 y33Var, d43 d43Var, tb0 tb0Var, List list2) {
        this.a = list;
        this.b = sb0Var;
        this.c = y33Var;
        this.d = d43Var;
        this.e = tb0Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof m43) {
                m43 m43Var = (m43) obj;
                List list = this.a;
                if (list == null) {
                    if (((qb0) m43Var).a != null) {
                        return false;
                    }
                } else if (!list.equals(((qb0) m43Var).a)) {
                    return false;
                }
                sb0 sb0Var = this.b;
                if (sb0Var == null) {
                    if (((qb0) m43Var).b != null) {
                        return false;
                    }
                } else if (!sb0Var.equals(((qb0) m43Var).b)) {
                    return false;
                }
                y33 y33Var = this.c;
                if (y33Var == null) {
                    if (((qb0) m43Var).c != null) {
                        return false;
                    }
                } else if (!y33Var.equals(((qb0) m43Var).c)) {
                    return false;
                }
                d43 d43Var = this.d;
                if (d43Var == null) {
                    if (((qb0) m43Var).d != null) {
                        return false;
                    }
                } else if (!d43Var.equals(((qb0) m43Var).d)) {
                    return false;
                }
                qb0 qb0Var = (qb0) m43Var;
                if (this.e.equals(qb0Var.e) && this.f.equals(qb0Var.f)) {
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
        sb0 sb0Var = this.b;
        if (sb0Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = sb0Var.hashCode();
        }
        int i3 = (i2 ^ hashCode2) * 1000003;
        y33 y33Var = this.c;
        if (y33Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = y33Var.hashCode();
        }
        int i4 = (i3 ^ hashCode3) * 1000003;
        d43 d43Var = this.d;
        if (d43Var != null) {
            i = d43Var.hashCode();
        }
        return ((((i4 ^ i) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
