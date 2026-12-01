package defpackage;

import java.util.List;
public final class g90 extends t03 {
    public final List a;
    public final i90 b;
    public final f03 c;
    public final k03 d;
    public final j90 e;
    public final List f;

    public g90(List list, i90 i90Var, f03 f03Var, k03 k03Var, j90 j90Var, List list2) {
        this.a = list;
        this.b = i90Var;
        this.c = f03Var;
        this.d = k03Var;
        this.e = j90Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof t03) {
                t03 t03Var = (t03) obj;
                List list = this.a;
                if (list == null) {
                    if (((g90) t03Var).a != null) {
                        return false;
                    }
                } else if (!list.equals(((g90) t03Var).a)) {
                    return false;
                }
                i90 i90Var = this.b;
                if (i90Var == null) {
                    if (((g90) t03Var).b != null) {
                        return false;
                    }
                } else if (!i90Var.equals(((g90) t03Var).b)) {
                    return false;
                }
                f03 f03Var = this.c;
                if (f03Var == null) {
                    if (((g90) t03Var).c != null) {
                        return false;
                    }
                } else if (!f03Var.equals(((g90) t03Var).c)) {
                    return false;
                }
                k03 k03Var = this.d;
                if (k03Var == null) {
                    if (((g90) t03Var).d != null) {
                        return false;
                    }
                } else if (!k03Var.equals(((g90) t03Var).d)) {
                    return false;
                }
                g90 g90Var = (g90) t03Var;
                if (this.e.equals(g90Var.e) && this.f.equals(g90Var.f)) {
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
        i90 i90Var = this.b;
        if (i90Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = i90Var.hashCode();
        }
        int i3 = (i2 ^ hashCode2) * 1000003;
        f03 f03Var = this.c;
        if (f03Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = f03Var.hashCode();
        }
        int i4 = (i3 ^ hashCode3) * 1000003;
        k03 k03Var = this.d;
        if (k03Var != null) {
            i = k03Var.hashCode();
        }
        return ((((i4 ^ i) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
