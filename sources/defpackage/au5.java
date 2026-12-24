package defpackage;

import j$.util.Objects;
public final class au5 {
    public final ix4 a;
    public final String b;
    public final String c;

    public au5(ix4 ix4Var, String str, String str2) {
        hx4 a = ix4Var.a();
        a.a = null;
        a.l = null;
        this.a = new ix4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof au5) {
                au5 au5Var = (au5) obj;
                if (this.a.equals(au5Var.a) && Objects.equals(this.b, au5Var.b) && Objects.equals(this.c, au5Var.c)) {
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
