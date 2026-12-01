package defpackage;
public final class lu5 {
    public final int a;
    public final int b;

    public lu5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && lu5.class == obj.getClass()) {
            lu5 lu5Var = (lu5) obj;
            if (this.a == lu5Var.a && this.b == lu5Var.b) {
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
        return nm9.k(sb, this.b, ")");
    }
}
