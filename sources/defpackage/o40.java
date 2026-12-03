package defpackage;

import j$.util.Objects;
public final class o40 {
    public final cr4 a;
    public final es5 b;
    public final wxb c;
    public final r37 d;

    public o40(gea geaVar) {
        this.a = (cr4) geaVar.a;
        this.b = (es5) geaVar.b;
        this.c = (wxb) geaVar.c;
        this.d = (r37) geaVar.d;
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
        es5 es5Var = this.b;
        if (es5Var == null) {
            hashCode = 0;
        } else {
            hashCode = es5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        r37 r37Var = this.d;
        if (r37Var != null) {
            i = r37Var.hashCode();
        }
        return hashCode3 + i;
    }
}
