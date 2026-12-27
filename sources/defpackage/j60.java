package defpackage;

import j$.util.Objects;
public final class j60 {
    public final cx4 a;
    public final q06 b;
    public final awd c;
    public final xc7 d;

    public j60(ira iraVar) {
        this.a = (cx4) iraVar.b;
        this.b = (q06) iraVar.c;
        this.c = (awd) iraVar.d;
        this.d = (xc7) iraVar.e;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof j60) {
                j60 j60Var = (j60) obj;
                if (this.a.equals(j60Var.a) && Objects.equals(this.b, j60Var.b) && this.c.equals(j60Var.c) && Objects.equals(this.d, j60Var.d)) {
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
        q06 q06Var = this.b;
        if (q06Var == null) {
            hashCode = 0;
        } else {
            hashCode = q06Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        xc7 xc7Var = this.d;
        if (xc7Var != null) {
            i = xc7Var.hashCode();
        }
        return hashCode3 + i;
    }
}
