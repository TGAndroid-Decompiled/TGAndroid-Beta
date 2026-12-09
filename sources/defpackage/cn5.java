package defpackage;

import j$.util.Objects;
public final class cn5 {
    public final ur4 a;
    public final String b;
    public final String c;

    public cn5(ur4 ur4Var, String str, String str2) {
        tr4 a = ur4Var.a();
        a.a = null;
        a.l = null;
        this.a = new ur4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof cn5) {
                cn5 cn5Var = (cn5) obj;
                if (this.a.equals(cn5Var.a) && Objects.equals(this.b, cn5Var.b) && Objects.equals(this.c, cn5Var.c)) {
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
