package defpackage;

import j$.util.Objects;
public final class kl5 {
    public final dr4 a;
    public final String b;
    public final String c;

    public kl5(dr4 dr4Var, String str, String str2) {
        cr4 a = dr4Var.a();
        a.a = null;
        a.l = null;
        this.a = new dr4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof kl5) {
                kl5 kl5Var = (kl5) obj;
                if (this.a.equals(kl5Var.a) && Objects.equals(this.b, kl5Var.b) && Objects.equals(this.c, kl5Var.c)) {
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
