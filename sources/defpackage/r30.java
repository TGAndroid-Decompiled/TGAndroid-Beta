package defpackage;

import j$.util.Objects;
public final class r30 {
    public final np4 a;
    public final oq5 b;
    public final xvb c;
    public final a27 d;

    public r30(nca ncaVar) {
        this.a = (np4) ncaVar.a;
        this.b = (oq5) ncaVar.b;
        this.c = (xvb) ncaVar.c;
        this.d = (a27) ncaVar.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof r30) {
                r30 r30Var = (r30) obj;
                if (this.a.equals(r30Var.a) && Objects.equals(this.b, r30Var.b) && this.c.equals(r30Var.c) && Objects.equals(this.d, r30Var.d)) {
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
        oq5 oq5Var = this.b;
        if (oq5Var == null) {
            hashCode = 0;
        } else {
            hashCode = oq5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        a27 a27Var = this.d;
        if (a27Var != null) {
            i = a27Var.hashCode();
        }
        return hashCode3 + i;
    }
}
