package defpackage;
public final class e46 {
    public final int a;
    public final int b;

    public e46(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e46.class == obj.getClass()) {
            e46 e46Var = (e46) obj;
            if (this.a == e46Var.a && this.b == e46Var.b) {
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
        return bxb.j(sb, this.b, ")");
    }
}
