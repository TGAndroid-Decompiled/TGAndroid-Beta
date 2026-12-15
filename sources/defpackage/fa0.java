package defpackage;

import java.util.List;
public final class fa0 extends g23 {
    public final List a;
    public final ha0 b;
    public final s13 c;
    public final x13 d;
    public final ia0 e;
    public final List f;

    public fa0(List list, ha0 ha0Var, s13 s13Var, x13 x13Var, ia0 ia0Var, List list2) {
        this.a = list;
        this.b = ha0Var;
        this.c = s13Var;
        this.d = x13Var;
        this.e = ia0Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof g23) {
                g23 g23Var = (g23) obj;
                List list = this.a;
                if (list == null) {
                    if (((fa0) g23Var).a != null) {
                        return false;
                    }
                } else if (!list.equals(((fa0) g23Var).a)) {
                    return false;
                }
                ha0 ha0Var = this.b;
                if (ha0Var == null) {
                    if (((fa0) g23Var).b != null) {
                        return false;
                    }
                } else if (!ha0Var.equals(((fa0) g23Var).b)) {
                    return false;
                }
                s13 s13Var = this.c;
                if (s13Var == null) {
                    if (((fa0) g23Var).c != null) {
                        return false;
                    }
                } else if (!s13Var.equals(((fa0) g23Var).c)) {
                    return false;
                }
                x13 x13Var = this.d;
                if (x13Var == null) {
                    if (((fa0) g23Var).d != null) {
                        return false;
                    }
                } else if (!x13Var.equals(((fa0) g23Var).d)) {
                    return false;
                }
                fa0 fa0Var = (fa0) g23Var;
                if (this.e.equals(fa0Var.e) && this.f.equals(fa0Var.f)) {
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
        ha0 ha0Var = this.b;
        if (ha0Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = ha0Var.hashCode();
        }
        int i3 = (i2 ^ hashCode2) * 1000003;
        s13 s13Var = this.c;
        if (s13Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = s13Var.hashCode();
        }
        int i4 = (i3 ^ hashCode3) * 1000003;
        x13 x13Var = this.d;
        if (x13Var != null) {
            i = x13Var.hashCode();
        }
        return ((((i4 ^ i) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
