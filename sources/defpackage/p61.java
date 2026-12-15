package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class p61 extends v28 implements Serializable {
    public final fw4 a;
    public final v28 b;

    public p61(fw4 fw4Var, v28 v28Var) {
        this.a = fw4Var;
        this.b = v28Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        fw4 fw4Var = this.a;
        return this.b.compare(fw4Var.apply(obj), fw4Var.apply(obj2));
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof p61) {
                p61 p61Var = (p61) obj;
                if (this.a.equals(p61Var.a) && this.b.equals(p61Var.b)) {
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
