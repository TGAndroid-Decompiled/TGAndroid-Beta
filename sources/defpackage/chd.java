package defpackage;

import java.util.Arrays;
public final class chd {
    public final hp a;
    public final vb4 b;

    public chd(hp hpVar, vb4 vb4Var) {
        this.a = hpVar;
        this.b = vb4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof chd) {
            chd chdVar = (chd) obj;
            if (x5f.a(this.a, chdVar.a) && x5f.a(this.b, chdVar.b)) {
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
        vt4 vt4Var = new vt4(this);
        vt4Var.e(this.a, "key");
        vt4Var.e(this.b, "feature");
        return vt4Var.toString();
    }
}
