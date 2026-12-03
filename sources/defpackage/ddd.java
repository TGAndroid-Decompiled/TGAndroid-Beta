package defpackage;

import java.util.Arrays;
public final class ddd {
    public final uo a;
    public final bb4 b;

    public ddd(uo uoVar, bb4 bb4Var) {
        this.a = uoVar;
        this.b = bb4Var;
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
        up4 up4Var = new up4(this);
        up4Var.a(this.a, "key");
        up4Var.a(this.b, "feature");
        return up4Var.toString();
    }
}
