package defpackage;
public final class iy5 {
    public final int a;
    public final int b;

    public iy5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && iy5.class == obj.getClass()) {
            iy5 iy5Var = (iy5) obj;
            if (this.a == iy5Var.a && this.b == iy5Var.b) {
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
        return nu9.l(sb, this.b, ")");
    }
}
