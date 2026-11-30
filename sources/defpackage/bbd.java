package defpackage;

import java.util.Arrays;
public final class bbd {
    public final ho a;
    public final l94 b;

    public bbd(ho hoVar, l94 l94Var) {
        this.a = hoVar;
        this.b = l94Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bbd) {
            bbd bbdVar = (bbd) obj;
            if (nze.a(this.a, bbdVar.a) && nze.a(this.b, bbdVar.b)) {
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
        wn4 wn4Var = new wn4(this);
        wn4Var.a(this.a, "key");
        wn4Var.a(this.b, "feature");
        return wn4Var.toString();
    }
}
