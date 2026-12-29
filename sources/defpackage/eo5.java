package defpackage;

import j$.util.Objects;
public final class eo5 {
    public final et4 a;
    public final String b;
    public final String c;

    public eo5(et4 et4Var, String str, String str2) {
        dt4 a = et4Var.a();
        a.a = null;
        a.l = null;
        this.a = new et4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof eo5) {
                eo5 eo5Var = (eo5) obj;
                if (this.a.equals(eo5Var.a) && Objects.equals(this.b, eo5Var.b) && Objects.equals(this.c, eo5Var.c)) {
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
