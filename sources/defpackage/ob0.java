package defpackage;

import java.util.List;
public final class ob0 extends g43 {
    public final List a;
    public final qb0 b;
    public final s33 c;
    public final x33 d;
    public final rb0 e;
    public final List f;

    public ob0(List list, qb0 qb0Var, s33 s33Var, x33 x33Var, rb0 rb0Var, List list2) {
        this.a = list;
        this.b = qb0Var;
        this.c = s33Var;
        this.d = x33Var;
        this.e = rb0Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof g43) {
                g43 g43Var = (g43) obj;
                List list = this.a;
                if (list == null) {
                    if (((ob0) g43Var).a != null) {
                        return false;
                    }
                } else if (!list.equals(((ob0) g43Var).a)) {
                    return false;
                }
                qb0 qb0Var = this.b;
                if (qb0Var == null) {
                    if (((ob0) g43Var).b != null) {
                        return false;
                    }
                } else if (!qb0Var.equals(((ob0) g43Var).b)) {
                    return false;
                }
                s33 s33Var = this.c;
                if (s33Var == null) {
                    if (((ob0) g43Var).c != null) {
                        return false;
                    }
                } else if (!s33Var.equals(((ob0) g43Var).c)) {
                    return false;
                }
                x33 x33Var = this.d;
                if (x33Var == null) {
                    if (((ob0) g43Var).d != null) {
                        return false;
                    }
                } else if (!x33Var.equals(((ob0) g43Var).d)) {
                    return false;
                }
                ob0 ob0Var = (ob0) g43Var;
                if (this.e.equals(ob0Var.e) && this.f.equals(ob0Var.f)) {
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
        qb0 qb0Var = this.b;
        if (qb0Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = qb0Var.hashCode();
        }
        int i3 = (i2 ^ hashCode2) * 1000003;
        s33 s33Var = this.c;
        if (s33Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = s33Var.hashCode();
        }
        int i4 = (i3 ^ hashCode3) * 1000003;
        x33 x33Var = this.d;
        if (x33Var != null) {
            i = x33Var.hashCode();
        }
        return ((((i4 ^ i) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
