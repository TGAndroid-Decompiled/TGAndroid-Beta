package defpackage;

import java.util.Arrays;
public final class sed {
    public final uo a;
    public final ab4 b;

    public sed(uo uoVar, ab4 ab4Var) {
        this.a = uoVar;
        this.b = ab4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sed) {
            sed sedVar = (sed) obj;
            if (k3f.a(this.a, sedVar.a) && k3f.a(this.b, sedVar.b)) {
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
        cq4 cq4Var = new cq4(this);
        cq4Var.a(this.a, "key");
        cq4Var.a(this.b, "feature");
        return cq4Var.toString();
    }
}
