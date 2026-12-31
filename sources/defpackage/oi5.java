package defpackage;

import j$.util.Objects;
public final class oi5 {
    public final long a;
    public final int b;

    public oi5(fac facVar) {
        long E0 = z77.E0(facVar);
        int i = facVar.id;
        this.a = E0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && oi5.class == obj.getClass()) {
            oi5 oi5Var = (oi5) obj;
            if (this.a == oi5Var.a && this.b == oi5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
