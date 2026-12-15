package defpackage;

import j$.util.Objects;
public final class a50 {
    public final is4 a;
    public final xu5 b;
    public final l2c c;
    public final c67 d;

    public a50(cia ciaVar) {
        this.a = (is4) ciaVar.b;
        this.b = (xu5) ciaVar.c;
        this.c = (l2c) ciaVar.d;
        this.d = (c67) ciaVar.e;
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
        xu5 xu5Var = this.b;
        if (xu5Var == null) {
            hashCode = 0;
        } else {
            hashCode = xu5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        c67 c67Var = this.d;
        if (c67Var != null) {
            i = c67Var.hashCode();
        }
        return hashCode3 + i;
    }
}
