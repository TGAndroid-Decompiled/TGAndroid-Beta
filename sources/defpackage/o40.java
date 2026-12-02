package defpackage;

import j$.util.Objects;
public final class o40 {
    public final dr4 a;
    public final fs5 b;
    public final xxb c;
    public final s37 d;

    public o40(hea heaVar) {
        this.a = (dr4) heaVar.a;
        this.b = (fs5) heaVar.b;
        this.c = (xxb) heaVar.c;
        this.d = (s37) heaVar.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof o40) {
                o40 o40Var = (o40) obj;
                if (this.a.equals(o40Var.a) && Objects.equals(this.b, o40Var.b) && this.c.equals(o40Var.c) && Objects.equals(this.d, o40Var.d)) {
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
        fs5 fs5Var = this.b;
        if (fs5Var == null) {
            hashCode = 0;
        } else {
            hashCode = fs5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        s37 s37Var = this.d;
        if (s37Var != null) {
            i = s37Var.hashCode();
        }
        return hashCode3 + i;
    }
}
