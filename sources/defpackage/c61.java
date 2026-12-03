package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class c61 extends cz7 implements Serializable {
    public final xu4 a;
    public final cz7 b;

    public c61(xu4 xu4Var, cz7 cz7Var) {
        this.a = xu4Var;
        this.b = cz7Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        xu4 xu4Var = this.a;
        return this.b.compare(xu4Var.apply(obj), xu4Var.apply(obj2));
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
