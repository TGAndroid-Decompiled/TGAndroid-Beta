package defpackage;

import java.util.Arrays;
public final class v9d {
    public final hp a;
    public final da4 b;

    public v9d(hp hpVar, da4 da4Var) {
        this.a = hpVar;
        this.b = da4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v9d) {
            v9d v9dVar = (v9d) obj;
            if (fye.a(this.a, v9dVar.a) && fye.a(this.b, v9dVar.b)) {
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
        do4 do4Var = new do4(this);
        do4Var.a(this.a, "key");
        do4Var.a(this.b, "feature");
        return do4Var.toString();
    }
}
