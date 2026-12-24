package defpackage;

import j$.util.Objects;
public final class l60 {
    public final ix4 a;
    public final y06 b;
    public final wcc c;
    public final fd7 d;

    public l60(qra qraVar) {
        this.a = (ix4) qraVar.b;
        this.b = (y06) qraVar.c;
        this.c = (wcc) qraVar.d;
        this.d = (fd7) qraVar.e;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof l60) {
                l60 l60Var = (l60) obj;
                if (this.a.equals(l60Var.a) && Objects.equals(this.b, l60Var.b) && this.c.equals(l60Var.c) && Objects.equals(this.d, l60Var.d)) {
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
        y06 y06Var = this.b;
        if (y06Var == null) {
            hashCode = 0;
        } else {
            hashCode = y06Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        fd7 fd7Var = this.d;
        if (fd7Var != null) {
            i = fd7Var.hashCode();
        }
        return hashCode3 + i;
    }
}
