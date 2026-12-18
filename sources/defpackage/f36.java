package defpackage;
public final class f36 extends bx5 {
    public final String b;
    public final String c;
    public final String d;

    public f36(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && f36.class == obj.getClass()) {
                f36 f36Var = (f36) obj;
                if (this.c.equals(f36Var.c) && this.b.equals(f36Var.b) && this.d.equals(f36Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.d.hashCode() + xv2.k(xv2.k(527, 31, this.b), 31, this.c);
    }

    @Override
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
