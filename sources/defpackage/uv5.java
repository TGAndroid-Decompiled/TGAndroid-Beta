package defpackage;
public final class uv5 {
    public final int a;
    public final int b;

    public uv5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && uv5.class == obj.getClass()) {
            uv5 uv5Var = (uv5) obj;
            if (this.a == uv5Var.a && this.b == uv5Var.b) {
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
        return to9.l(sb, this.b, ")");
    }
}
