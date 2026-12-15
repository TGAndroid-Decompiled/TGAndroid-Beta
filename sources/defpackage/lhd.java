package defpackage;

import java.util.Arrays;
public final class lhd {
    public final hp a;
    public final xb4 b;

    public lhd(hp hpVar, xb4 xb4Var) {
        this.a = hpVar;
        this.b = xb4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lhd) {
            lhd lhdVar = (lhd) obj;
            if (h6f.a(this.a, lhdVar.a) && h6f.a(this.b, lhdVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        xt4 xt4Var = new xt4(this);
        xt4Var.e(this.a, "key");
        xt4Var.e(this.b, "feature");
        return xt4Var.toString();
    }
}
