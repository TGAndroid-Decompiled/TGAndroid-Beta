package defpackage;
public final class ls5 {
    public final int a;
    public final int b;

    public ls5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ls5.class == obj.getClass()) {
            ls5 ls5Var = (ls5) obj;
            if (this.a == ls5Var.a && this.b == ls5Var.b) {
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
        return ck9.l(sb, this.b, ")");
    }
}
