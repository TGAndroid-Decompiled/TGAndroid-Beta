package defpackage;

import j$.util.Objects;
public final class co5 {
    public final dt4 a;
    public final String b;
    public final String c;

    public co5(dt4 dt4Var, String str, String str2) {
        ct4 a = dt4Var.a();
        a.a = null;
        a.l = null;
        this.a = new dt4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof co5) {
                co5 co5Var = (co5) obj;
                if (this.a.equals(co5Var.a) && Objects.equals(this.b, co5Var.b) && Objects.equals(this.c, co5Var.c)) {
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
