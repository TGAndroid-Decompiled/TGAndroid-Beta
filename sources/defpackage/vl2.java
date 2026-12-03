package defpackage;
public final class vl2 {
    public final String a;
    public final String b;

    public vl2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vl2) {
            vl2 vl2Var = (vl2) obj;
            if (this.a.equals(vl2Var.a) && this.b.equals(vl2Var.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
