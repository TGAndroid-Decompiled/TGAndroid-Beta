package defpackage;

import java.util.List;
public final class qa0 extends l33 {
    public final List a;
    public final sa0 b;
    public final x23 c;
    public final c33 d;
    public final ta0 e;
    public final List f;

    public qa0(List list, sa0 sa0Var, x23 x23Var, c33 c33Var, ta0 ta0Var, List list2) {
        this.a = list;
        this.b = sa0Var;
        this.c = x23Var;
        this.d = c33Var;
        this.e = ta0Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof l33) {
                l33 l33Var = (l33) obj;
                List list = this.a;
                if (list == null) {
                    if (((qa0) l33Var).a != null) {
                        return false;
                    }
                } else if (!list.equals(((qa0) l33Var).a)) {
                    return false;
                }
                sa0 sa0Var = this.b;
                if (sa0Var == null) {
                    if (((qa0) l33Var).b != null) {
                        return false;
                    }
                } else if (!sa0Var.equals(((qa0) l33Var).b)) {
                    return false;
                }
                x23 x23Var = this.c;
                if (x23Var == null) {
                    if (((qa0) l33Var).c != null) {
                        return false;
                    }
                } else if (!x23Var.equals(((qa0) l33Var).c)) {
                    return false;
                }
                c33 c33Var = this.d;
                if (c33Var == null) {
                    if (((qa0) l33Var).d != null) {
                        return false;
                    }
                } else if (!c33Var.equals(((qa0) l33Var).d)) {
                    return false;
                }
                qa0 qa0Var = (qa0) l33Var;
                if (this.e.equals(qa0Var.e) && this.f.equals(qa0Var.f)) {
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
        sa0 sa0Var = this.b;
        if (sa0Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = sa0Var.hashCode();
        }
        int i3 = (i2 ^ hashCode2) * 1000003;
        x23 x23Var = this.c;
        if (x23Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = x23Var.hashCode();
        }
        int i4 = (i3 ^ hashCode3) * 1000003;
        c33 c33Var = this.d;
        if (c33Var != null) {
            i = c33Var.hashCode();
        }
        return ((((i4 ^ i) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
