package defpackage;

import java.util.Arrays;
public final class csd {
    public final ip a;
    public final lf4 b;

    public csd(ip ipVar, lf4 lf4Var) {
        this.a = ipVar;
        this.b = lf4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof csd) {
            csd csdVar = (csd) obj;
            if (ghf.a(this.a, csdVar.a) && ghf.a(this.b, csdVar.b)) {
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
        lu4 lu4Var = new lu4(this);
        lu4Var.f(this.a, "key");
        lu4Var.f(this.b, "feature");
        return lu4Var.toString();
    }
}
