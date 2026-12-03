package defpackage;
public final class hv5 {
    public final int a;
    public final int b;

    public hv5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hv5.class == obj.getClass()) {
            hv5 hv5Var = (hv5) obj;
            if (this.a == hv5Var.a && this.b == hv5Var.b) {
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
        return ep9.k(sb, this.b, ")");
    }
}
