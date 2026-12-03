package defpackage;
public final class kv5 extends qp5 {
    public final String b;
    public final String c;
    public final String d;

    public kv5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && kv5.class == obj.getClass()) {
                kv5 kv5Var = (kv5) obj;
                if (this.c.equals(kv5Var.c) && this.b.equals(kv5Var.b) && this.d.equals(kv5Var.d)) {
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
