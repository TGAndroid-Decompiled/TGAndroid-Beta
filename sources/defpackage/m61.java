package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class m61 extends h48 implements Serializable {
    public final kw4 a;
    public final h48 b;

    public m61(kw4 kw4Var, h48 h48Var) {
        this.a = kw4Var;
        this.b = h48Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        kw4 kw4Var = this.a;
        return this.b.compare(kw4Var.apply(obj), kw4Var.apply(obj2));
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof m61) {
                m61 m61Var = (m61) obj;
                if (this.a.equals(m61Var.a) && this.b.equals(m61Var.b)) {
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
