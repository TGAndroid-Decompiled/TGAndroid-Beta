package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class c61 extends k08 implements Serializable {
    public final fv4 a;
    public final k08 b;

    public c61(fv4 fv4Var, k08 k08Var) {
        this.a = fv4Var;
        this.b = k08Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        fv4 fv4Var = this.a;
        return this.b.compare(fv4Var.apply(obj), fv4Var.apply(obj2));
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof c61) {
                c61 c61Var = (c61) obj;
                if (this.a.equals(c61Var.a) && this.b.equals(c61Var.b)) {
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
