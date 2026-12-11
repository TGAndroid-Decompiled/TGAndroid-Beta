package defpackage;
public final class bx5 extends jr5 {
    public final String b;
    public final String c;
    public final String d;

    public bx5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && bx5.class == obj.getClass()) {
                bx5 bx5Var = (bx5) obj;
                if (this.c.equals(bx5Var.c) && this.b.equals(bx5Var.b) && this.d.equals(bx5Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.d.hashCode() + ku2.i(ku2.i(527, 31, this.b), 31, this.c);
    }

    @Override
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
