package defpackage;
public final class cv5 {
    public final int a;
    public final int b;

    public cv5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cv5.class == obj.getClass()) {
            cv5 cv5Var = (cv5) obj;
            if (this.a == cv5Var.a && this.b == cv5Var.b) {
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
        return loa.l(sb, this.b, ")");
    }
}
