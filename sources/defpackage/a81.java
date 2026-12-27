package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class a81 extends qa8 implements Serializable {
    public final g15 a;
    public final qa8 b;

    public a81(g15 g15Var, qa8 qa8Var) {
        this.a = g15Var;
        this.b = qa8Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        g15 g15Var = this.a;
        return this.b.compare(g15Var.apply(obj), g15Var.apply(obj2));
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof a81) {
                a81 a81Var = (a81) obj;
                if (this.a.equals(a81Var.a) && this.b.equals(a81Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
