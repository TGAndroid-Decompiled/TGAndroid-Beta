package defpackage;
public final class m46 extends iy5 {
    public final String b;
    public final String c;
    public final String d;

    public m46(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && m46.class == obj.getClass()) {
                m46 m46Var = (m46) obj;
                if (this.c.equals(m46Var.c) && this.b.equals(m46Var.b) && this.d.equals(m46Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.d.hashCode() + ax2.k(ax2.k(527, 31, this.b), 31, this.c);
    }

    @Override
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
