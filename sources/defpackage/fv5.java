package defpackage;
public final class fv5 {
    public final int a;
    public final int b;

    public fv5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fv5.class == obj.getClass()) {
            fv5 fv5Var = (fv5) obj;
            if (this.a == fv5Var.a && this.b == fv5Var.b) {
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
        return cn9.l(sb, this.b, ")");
    }
}
