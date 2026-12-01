package defpackage;
public final class mu5 {
    public final int a;
    public final int b;

    public mu5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mu5.class == obj.getClass()) {
            mu5 mu5Var = (mu5) obj;
            if (this.a == mu5Var.a && this.b == mu5Var.b) {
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
        return mm9.k(sb, this.b, ")");
    }
}
