package defpackage;

import j$.util.Objects;
public final class p40 {
    public final er4 a;
    public final gs5 b;
    public final wxb c;
    public final t37 d;

    public p40(hea heaVar) {
        this.a = (er4) heaVar.a;
        this.b = (gs5) heaVar.b;
        this.c = (wxb) heaVar.c;
        this.d = (t37) heaVar.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof p40) {
                p40 p40Var = (p40) obj;
                if (this.a.equals(p40Var.a) && Objects.equals(this.b, p40Var.b) && this.c.equals(p40Var.c) && Objects.equals(this.d, p40Var.d)) {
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
        gs5 gs5Var = this.b;
        if (gs5Var == null) {
            hashCode = 0;
        } else {
            hashCode = gs5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        t37 t37Var = this.d;
        if (t37Var != null) {
            i = t37Var.hashCode();
        }
        return hashCode3 + i;
    }
}
