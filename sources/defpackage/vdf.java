package defpackage;

import java.util.Arrays;
public final class vdf {
    public final gq a;
    public final ig4 b;

    public vdf(gq gqVar, ig4 ig4Var) {
        this.a = gqVar;
        this.b = ig4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vdf) {
            vdf vdfVar = (vdf) obj;
            if (a3h.a(this.a, vdfVar.a) && a3h.a(this.b, vdfVar.b)) {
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
        us4 us4Var = new us4(this);
        us4Var.d(this.a, "key");
        us4Var.d(this.b, "feature");
        return us4Var.toString();
    }
}
