package defpackage;

import j$.util.Objects;
public final class a50 {
    public final is4 a;
    public final vu5 b;
    public final j2c c;
    public final a67 d;

    public a50(aia aiaVar) {
        this.a = (is4) aiaVar.b;
        this.b = (vu5) aiaVar.c;
        this.c = (j2c) aiaVar.d;
        this.d = (a67) aiaVar.e;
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
        vu5 vu5Var = this.b;
        if (vu5Var == null) {
            hashCode = 0;
        } else {
            hashCode = vu5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        a67 a67Var = this.d;
        if (a67Var != null) {
            i = a67Var.hashCode();
        }
        return hashCode3 + i;
    }
}
