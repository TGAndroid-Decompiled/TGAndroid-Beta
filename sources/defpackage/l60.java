package defpackage;

import j$.util.Objects;
public final class l60 {
    public final gx4 a;
    public final u06 b;
    public final lbc c;
    public final qc7 d;

    public l60(qqa qqaVar) {
        this.a = (gx4) qqaVar.b;
        this.b = (u06) qqaVar.c;
        this.c = (lbc) qqaVar.d;
        this.d = (qc7) qqaVar.e;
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
        u06 u06Var = this.b;
        if (u06Var == null) {
            hashCode = 0;
        } else {
            hashCode = u06Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        qc7 qc7Var = this.d;
        if (qc7Var != null) {
            i = qc7Var.hashCode();
        }
        return hashCode3 + i;
    }
}
