package defpackage;

import j$.util.Objects;
public final class ll5 {
    public final er4 a;
    public final String b;
    public final String c;

    public ll5(er4 er4Var, String str, String str2) {
        dr4 a = er4Var.a();
        a.a = null;
        a.l = null;
        this.a = new er4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ll5) {
                ll5 ll5Var = (ll5) obj;
                if (this.a.equals(ll5Var.a) && Objects.equals(this.b, ll5Var.b) && Objects.equals(this.c, ll5Var.c)) {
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
