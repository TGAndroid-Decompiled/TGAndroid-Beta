package defpackage;

import j$.util.Objects;
public final class r40 {
    public final np4 a;
    public final gq5 b;
    public final cvb c;
    public final s17 d;

    public r40(nba nbaVar) {
        this.a = (np4) nbaVar.a;
        this.b = (gq5) nbaVar.b;
        this.c = (cvb) nbaVar.c;
        this.d = (s17) nbaVar.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof r40) {
                r40 r40Var = (r40) obj;
                if (this.a.equals(r40Var.a) && Objects.equals(this.b, r40Var.b) && this.c.equals(r40Var.c) && Objects.equals(this.d, r40Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 961;
        int i = 0;
        gq5 gq5Var = this.b;
        if (gq5Var == null) {
            hashCode = 0;
        } else {
            hashCode = gq5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        s17 s17Var = this.d;
        if (s17Var != null) {
            i = s17Var.hashCode();
        }
        return hashCode3 + i;
    }
}
