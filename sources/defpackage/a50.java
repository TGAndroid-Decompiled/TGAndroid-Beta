package defpackage;

import j$.util.Objects;
public final class a50 {
    public final fs4 a;
    public final su5 b;
    public final a2c c;
    public final w57 d;

    public a50(wha whaVar) {
        this.a = (fs4) whaVar.b;
        this.b = (su5) whaVar.c;
        this.c = (a2c) whaVar.d;
        this.d = (w57) whaVar.e;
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
        su5 su5Var = this.b;
        if (su5Var == null) {
            hashCode = 0;
        } else {
            hashCode = su5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        w57 w57Var = this.d;
        if (w57Var != null) {
            i = w57Var.hashCode();
        }
        return hashCode3 + i;
    }
}
