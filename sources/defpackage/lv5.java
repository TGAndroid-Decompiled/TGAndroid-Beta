package defpackage;
public final class lv5 extends rp5 {
    public final String b;
    public final String c;
    public final String d;

    public lv5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && lv5.class == obj.getClass()) {
                lv5 lv5Var = (lv5) obj;
                if (this.c.equals(lv5Var.c) && this.b.equals(lv5Var.b) && this.d.equals(lv5Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.d.hashCode() + wt2.j(wt2.j(527, 31, this.b), 31, this.c);
    }

    @Override
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
