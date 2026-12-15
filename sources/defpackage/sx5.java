package defpackage;
public final class sx5 {
    public final int a;
    public final int b;

    public sx5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && sx5.class == obj.getClass()) {
            sx5 sx5Var = (sx5) obj;
            if (this.a == sx5Var.a && this.b == sx5Var.b) {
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
        return ms9.k(sb, this.b, ")");
    }
}
