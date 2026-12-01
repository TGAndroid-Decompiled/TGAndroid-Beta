package defpackage;

import j$.util.Objects;
public final class pk5 {
    public final jq4 a;
    public final String b;
    public final String c;

    public pk5(jq4 jq4Var, String str, String str2) {
        iq4 a = jq4Var.a();
        a.a = null;
        a.l = null;
        this.a = new jq4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof pk5) {
                pk5 pk5Var = (pk5) obj;
                if (this.a.equals(pk5Var.a) && Objects.equals(this.b, pk5Var.b) && Objects.equals(this.c, pk5Var.c)) {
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
