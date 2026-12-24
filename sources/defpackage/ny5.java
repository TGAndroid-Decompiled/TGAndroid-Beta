package defpackage;
public final class ny5 extends us5 {
    public final String b;
    public final String c;
    public final String d;

    public ny5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ny5.class == obj.getClass()) {
                ny5 ny5Var = (ny5) obj;
                if (this.c.equals(ny5Var.c) && this.b.equals(ny5Var.b) && this.d.equals(ny5Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.d.hashCode() + xu2.h(xu2.h(527, 31, this.b), 31, this.c);
    }

    @Override
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
