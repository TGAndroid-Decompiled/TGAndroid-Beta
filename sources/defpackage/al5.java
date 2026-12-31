package defpackage;

import j$.util.Objects;
public final class al5 {
    public final qq4 a;
    public final String b;
    public final String c;

    public al5(qq4 qq4Var, String str, String str2) {
        pq4 a = qq4Var.a();
        a.a = null;
        a.l = null;
        this.a = new qq4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof al5) {
                al5 al5Var = (al5) obj;
                if (this.a.equals(al5Var.a) && Objects.equals(this.b, al5Var.b) && Objects.equals(this.c, al5Var.c)) {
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
