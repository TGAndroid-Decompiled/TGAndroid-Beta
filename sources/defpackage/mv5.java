package defpackage;
public final class mv5 extends sp5 {
    public final String b;
    public final String c;
    public final String d;

    public mv5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && mv5.class == obj.getClass()) {
                mv5 mv5Var = (mv5) obj;
                if (this.c.equals(mv5Var.c) && this.b.equals(mv5Var.b) && this.d.equals(mv5Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.d.hashCode() + zt2.i(zt2.i(527, 31, this.b), 31, this.c);
    }

    @Override
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
