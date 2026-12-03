package defpackage;

import j$.util.Objects;
public final class jl5 {
    public final cr4 a;
    public final String b;
    public final String c;

    public jl5(cr4 cr4Var, String str, String str2) {
        br4 a = cr4Var.a();
        a.a = null;
        a.l = null;
        this.a = new cr4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof jl5) {
                jl5 jl5Var = (jl5) obj;
                if (this.a.equals(jl5Var.a) && Objects.equals(this.b, jl5Var.b) && Objects.equals(this.c, jl5Var.c)) {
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
