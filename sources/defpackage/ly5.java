package defpackage;
public final class ly5 {
    public final int a;
    public final int b;

    public ly5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ly5.class == obj.getClass()) {
            ly5 ly5Var = (ly5) obj;
            if (this.a == ly5Var.a && this.b == ly5Var.b) {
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
        return emb.k(sb, this.b, ")");
    }
}
