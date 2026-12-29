package defpackage;
public final class my5 {
    public final int a;
    public final int b;

    public my5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && my5.class == obj.getClass()) {
            my5 my5Var = (my5) obj;
            if (this.a == my5Var.a && this.b == my5Var.b) {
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
        return mob.k(sb, this.b, ")");
    }
}
