package defpackage;

import j$.util.Objects;
public final class a50 {
    public final hs4 a;
    public final uu5 b;
    public final h2c c;
    public final z57 d;

    public a50(zha zhaVar) {
        this.a = (hs4) zhaVar.b;
        this.b = (uu5) zhaVar.c;
        this.c = (h2c) zhaVar.d;
        this.d = (z57) zhaVar.e;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a50) {
                a50 a50Var = (a50) obj;
                if (this.a.equals(a50Var.a) && Objects.equals(this.b, a50Var.b) && this.c.equals(a50Var.c) && Objects.equals(this.d, a50Var.d)) {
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
        uu5 uu5Var = this.b;
        if (uu5Var == null) {
            hashCode = 0;
        } else {
            hashCode = uu5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        z57 z57Var = this.d;
        if (z57Var != null) {
            i = z57Var.hashCode();
        }
        return hashCode3 + i;
    }
}
