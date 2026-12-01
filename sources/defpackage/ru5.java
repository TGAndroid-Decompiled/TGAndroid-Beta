package defpackage;
public final class ru5 extends xo5 {
    public final String b;
    public final String c;
    public final String d;

    public ru5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ru5.class == obj.getClass()) {
                ru5 ru5Var = (ru5) obj;
                if (this.c.equals(ru5Var.c) && this.b.equals(ru5Var.b) && this.d.equals(ru5Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.d.hashCode() + et2.j(et2.j(527, 31, this.b), 31, this.c);
    }

    @Override
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
