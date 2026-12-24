package defpackage;

import java.util.Arrays;
public final class pud {
    public final iq a;
    public final pg4 b;

    public pud(iq iqVar, pg4 pg4Var) {
        this.a = iqVar;
        this.b = pg4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pud) {
            pud pudVar = (pud) obj;
            if (tjf.a(this.a, pudVar.a) && tjf.a(this.b, pudVar.b)) {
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
        ct4 ct4Var = new ct4(this);
        ct4Var.b(this.a, "key");
        ct4Var.b(this.b, "feature");
        return ct4Var.toString();
    }
}
