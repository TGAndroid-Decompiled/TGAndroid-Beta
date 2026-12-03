package defpackage;

import java.util.Arrays;
public final class ddd {
    public final to a;
    public final ab4 b;

    public ddd(to toVar, ab4 ab4Var) {
        this.a = toVar;
        this.b = ab4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ddd) {
            ddd dddVar = (ddd) obj;
            if (p1f.a(this.a, dddVar.a) && p1f.a(this.b, dddVar.b)) {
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
        sp4 sp4Var = new sp4(this);
        sp4Var.a(this.a, "key");
        sp4Var.a(this.b, "feature");
        return sp4Var.toString();
    }
}
