package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class b61 extends cz7 implements Serializable {
    public final wu4 a;
    public final cz7 b;

    public b61(wu4 wu4Var, cz7 cz7Var) {
        this.a = wu4Var;
        this.b = cz7Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        wu4 wu4Var = this.a;
        return this.b.compare(wu4Var.apply(obj), wu4Var.apply(obj2));
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof b61) {
                b61 b61Var = (b61) obj;
                if (this.a.equals(b61Var.a) && this.b.equals(b61Var.b)) {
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
