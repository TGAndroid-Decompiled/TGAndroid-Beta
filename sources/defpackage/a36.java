package defpackage;
public final class a36 {
    public final int a;
    public final int b;

    public a36(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a36.class == obj.getClass()) {
            a36 a36Var = (a36) obj;
            if (this.a == a36Var.a && this.b == a36Var.b) {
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
        return cyb.h(sb, this.b, ")");
    }
}
