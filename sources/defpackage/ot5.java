package defpackage;
public final class ot5 {
    public final int a;
    public final int b;

    public ot5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ot5.class == obj.getClass()) {
            ot5 ot5Var = (ot5) obj;
            if (this.a == ot5Var.a && this.b == ot5Var.b) {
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
        return jl9.k(sb, this.b, ")");
    }
}
