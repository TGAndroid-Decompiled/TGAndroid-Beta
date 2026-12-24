package defpackage;
public final class h46 {
    public final int a;
    public final int b;

    public h46(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h46.class == obj.getClass()) {
            h46 h46Var = (h46) obj;
            if (this.a == h46Var.a && this.b == h46Var.b) {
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
        return xyb.i(sb, this.b, ")");
    }
}
