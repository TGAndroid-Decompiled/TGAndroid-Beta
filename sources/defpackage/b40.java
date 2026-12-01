package defpackage;

import j$.util.Objects;
public final class b40 {
    public final kq4 a;
    public final lr5 b;
    public final cxb c;
    public final z27 d;

    public b40(rda rdaVar) {
        this.a = (kq4) rdaVar.a;
        this.b = (lr5) rdaVar.b;
        this.c = (cxb) rdaVar.c;
        this.d = (z27) rdaVar.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b40) {
                b40 b40Var = (b40) obj;
                if (this.a.equals(b40Var.a) && Objects.equals(this.b, b40Var.b) && this.c.equals(b40Var.c) && Objects.equals(this.d, b40Var.d)) {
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
        lr5 lr5Var = this.b;
        if (lr5Var == null) {
            hashCode = 0;
        } else {
            hashCode = lr5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        z27 z27Var = this.d;
        if (z27Var != null) {
            i = z27Var.hashCode();
        }
        return hashCode3 + i;
    }
}
