package defpackage;

import j$.util.Objects;
public final class bo5 {
    public final is4 a;
    public final String b;
    public final String c;

    public bo5(is4 is4Var, String str, String str2) {
        hs4 a = is4Var.a();
        a.a = null;
        a.l = null;
        this.a = new is4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof bo5) {
                bo5 bo5Var = (bo5) obj;
                if (this.a.equals(bo5Var.a) && Objects.equals(this.b, bo5Var.b) && Objects.equals(this.c, bo5Var.c)) {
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
