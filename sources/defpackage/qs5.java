package defpackage;
public final class qs5 extends vm5 {
    public final String b;
    public final String c;
    public final String d;

    public qs5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && qs5.class == obj.getClass()) {
                qs5 qs5Var = (qs5) obj;
                if (this.c.equals(qs5Var.c) && this.b.equals(qs5Var.b) && this.d.equals(qs5Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.d.hashCode() + ks2.j(ks2.j(527, 31, this.b), 31, this.c);
    }

    @Override
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
