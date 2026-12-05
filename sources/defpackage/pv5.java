package defpackage;
public final class pv5 {
    public final int a;
    public final int b;

    public pv5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pv5.class == obj.getClass()) {
            pv5 pv5Var = (pv5) obj;
            if (this.a == pv5Var.a && this.b == pv5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntSize(");
        sb.append(this.a);
        sb.append(", ");
        return io9.k(sb, this.b, ")");
    }
}
