package defpackage;

import j$.util.Objects;
public final class sl5 {
    public final mr4 a;
    public final String b;
    public final String c;

    public sl5(mr4 mr4Var, String str, String str2) {
        lr4 a = mr4Var.a();
        a.a = null;
        a.l = null;
        this.a = new mr4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof sl5) {
                sl5 sl5Var = (sl5) obj;
                if (this.a.equals(sl5Var.a) && Objects.equals(this.b, sl5Var.b) && Objects.equals(this.c, sl5Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
