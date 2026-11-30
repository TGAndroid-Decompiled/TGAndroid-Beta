package defpackage;

import java.util.Arrays;
public final class j9d {
    public final go a;
    public final j94 b;

    public j9d(go goVar, j94 j94Var) {
        this.a = goVar;
        this.b = j94Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j9d) {
            j9d j9dVar = (j9d) obj;
            if (txe.a(this.a, j9dVar.a) && txe.a(this.b, j9dVar.b)) {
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
        rn4 rn4Var = new rn4(this);
        rn4Var.a(this.a, "key");
        rn4Var.a(this.b, "feature");
        return rn4Var.toString();
    }
}
