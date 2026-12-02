package defpackage;
public final class gv5 {
    public final int a;
    public final int b;

    public gv5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && gv5.class == obj.getClass()) {
            gv5 gv5Var = (gv5) obj;
            if (this.a == gv5Var.a && this.b == gv5Var.b) {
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
        return dn9.l(sb, this.b, ")");
    }
}
