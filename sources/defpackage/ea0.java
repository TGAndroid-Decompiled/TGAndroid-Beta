package defpackage;

import java.util.List;
public final class ea0 extends w13 {
    public final List a;
    public final ga0 b;
    public final i13 c;
    public final n13 d;
    public final ha0 e;
    public final List f;

    public ea0(List list, ga0 ga0Var, i13 i13Var, n13 n13Var, ha0 ha0Var, List list2) {
        this.a = list;
        this.b = ga0Var;
        this.c = i13Var;
        this.d = n13Var;
        this.e = ha0Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof w13) {
                w13 w13Var = (w13) obj;
                List list = this.a;
                if (list == null) {
                    if (((ea0) w13Var).a != null) {
                        return false;
                    }
                } else if (!list.equals(((ea0) w13Var).a)) {
                    return false;
                }
                ga0 ga0Var = this.b;
                if (ga0Var == null) {
                    if (((ea0) w13Var).b != null) {
                        return false;
                    }
                } else if (!ga0Var.equals(((ea0) w13Var).b)) {
                    return false;
                }
                i13 i13Var = this.c;
                if (i13Var == null) {
                    if (((ea0) w13Var).c != null) {
                        return false;
                    }
                } else if (!i13Var.equals(((ea0) w13Var).c)) {
                    return false;
                }
                n13 n13Var = this.d;
                if (n13Var == null) {
                    if (((ea0) w13Var).d != null) {
                        return false;
                    }
                } else if (!n13Var.equals(((ea0) w13Var).d)) {
                    return false;
                }
                ea0 ea0Var = (ea0) w13Var;
                if (this.e.equals(ea0Var.e) && this.f.equals(ea0Var.f)) {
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
        ga0 ga0Var = this.b;
        if (ga0Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = ga0Var.hashCode();
        }
        int i3 = (i2 ^ hashCode2) * 1000003;
        i13 i13Var = this.c;
        if (i13Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = i13Var.hashCode();
        }
        int i4 = (i3 ^ hashCode3) * 1000003;
        n13 n13Var = this.d;
        if (n13Var != null) {
            i = n13Var.hashCode();
        }
        return ((((i4 ^ i) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
