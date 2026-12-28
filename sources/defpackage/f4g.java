package defpackage;

import java.util.Arrays;
public final class f4g {
    public final tp a;
    public final sc4 b;

    public f4g(tp tpVar, sc4 sc4Var) {
        this.a = tpVar;
        this.b = sc4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f4g) {
            f4g f4gVar = (f4g) obj;
            if (tth.a(this.a, f4gVar.a) && tth.a(this.b, f4gVar.b)) {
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
        jf4 jf4Var = new jf4(this);
        jf4Var.r(this.a, "key");
        jf4Var.r(this.b, "feature");
        return jf4Var.toString();
    }
}
