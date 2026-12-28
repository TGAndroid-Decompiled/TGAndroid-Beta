package defpackage;

import j$.util.Objects;
public final class u50 {
    public final dt4 a;
    public final av5 b;
    public final cne c;
    public final a67 d;

    public u50(fha fhaVar) {
        this.a = (dt4) fhaVar.b;
        this.b = (av5) fhaVar.c;
        this.c = (cne) fhaVar.d;
        this.d = (a67) fhaVar.e;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof u50) {
                u50 u50Var = (u50) obj;
                if (this.a.equals(u50Var.a) && Objects.equals(this.b, u50Var.b) && this.c.equals(u50Var.c) && Objects.equals(this.d, u50Var.d)) {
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
        av5 av5Var = this.b;
        if (av5Var == null) {
            hashCode = 0;
        } else {
            hashCode = av5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        a67 a67Var = this.d;
        if (a67Var != null) {
            i = a67Var.hashCode();
        }
        return hashCode3 + i;
    }
}
