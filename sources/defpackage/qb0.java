package defpackage;

import java.util.List;
public final class qb0 extends o43 {
    public final List a;
    public final sb0 b;
    public final a43 c;
    public final f43 d;
    public final tb0 e;
    public final List f;

    public qb0(List list, sb0 sb0Var, a43 a43Var, f43 f43Var, tb0 tb0Var, List list2) {
        this.a = list;
        this.b = sb0Var;
        this.c = a43Var;
        this.d = f43Var;
        this.e = tb0Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof o43) {
                o43 o43Var = (o43) obj;
                List list = this.a;
                if (list == null) {
                    if (((qb0) o43Var).a != null) {
                        return false;
                    }
                } else if (!list.equals(((qb0) o43Var).a)) {
                    return false;
                }
                sb0 sb0Var = this.b;
                if (sb0Var == null) {
                    if (((qb0) o43Var).b != null) {
                        return false;
                    }
                } else if (!sb0Var.equals(((qb0) o43Var).b)) {
                    return false;
                }
                a43 a43Var = this.c;
                if (a43Var == null) {
                    if (((qb0) o43Var).c != null) {
                        return false;
                    }
                } else if (!a43Var.equals(((qb0) o43Var).c)) {
                    return false;
                }
                f43 f43Var = this.d;
                if (f43Var == null) {
                    if (((qb0) o43Var).d != null) {
                        return false;
                    }
                } else if (!f43Var.equals(((qb0) o43Var).d)) {
                    return false;
                }
                qb0 qb0Var = (qb0) o43Var;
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
        a43 a43Var = this.c;
        if (a43Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = a43Var.hashCode();
        }
        int i4 = (i3 ^ hashCode3) * 1000003;
        f43 f43Var = this.d;
        if (f43Var != null) {
            i = f43Var.hashCode();
        }
        return ((((i4 ^ i) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
