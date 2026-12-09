package defpackage;
public final class dx5 extends kr5 {
    public final String b;
    public final String c;
    public final String d;

    public dx5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && dx5.class == obj.getClass()) {
                dx5 dx5Var = (dx5) obj;
                if (this.c.equals(dx5Var.c) && this.b.equals(dx5Var.b) && this.d.equals(dx5Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.d.hashCode() + lu2.i(lu2.i(527, 31, this.b), 31, this.c);
    }

    @Override
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
