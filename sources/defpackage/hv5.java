package defpackage;
public final class hv5 extends fp5 {
    public final String b;
    public final String c;
    public final String d;

    public hv5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && hv5.class == obj.getClass()) {
                hv5 hv5Var = (hv5) obj;
                if (this.c.equals(hv5Var.c) && this.b.equals(hv5Var.b) && this.d.equals(hv5Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.d.hashCode() + os2.k(os2.k(527, 31, this.b), 31, this.c);
    }

    @Override
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
