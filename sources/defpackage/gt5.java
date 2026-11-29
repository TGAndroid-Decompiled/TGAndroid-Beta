package defpackage;
public final class gt5 {
    public final int a;
    public final int b;

    public gt5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && gt5.class == obj.getClass()) {
            gt5 gt5Var = (gt5) obj;
            if (this.a == gt5Var.a && this.b == gt5Var.b) {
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
        return mk9.l(sb, this.b, ")");
    }
}
