package defpackage;

import j$.util.Objects;
public final class bn5 {
    public final sr4 a;
    public final String b;
    public final String c;

    public bn5(sr4 sr4Var, String str, String str2) {
        rr4 a = sr4Var.a();
        a.a = null;
        a.l = null;
        this.a = new sr4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof bn5) {
                bn5 bn5Var = (bn5) obj;
                if (this.a.equals(bn5Var.a) && Objects.equals(this.b, bn5Var.b) && Objects.equals(this.c, bn5Var.c)) {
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
