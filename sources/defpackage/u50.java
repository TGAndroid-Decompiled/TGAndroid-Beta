package defpackage;

import j$.util.Objects;
public final class u50 {
    public final et4 a;
    public final cv5 b;
    public final dqe c;
    public final h77 d;

    public u50(zia ziaVar) {
        this.a = (et4) ziaVar.b;
        this.b = (cv5) ziaVar.c;
        this.c = (dqe) ziaVar.d;
        this.d = (h77) ziaVar.e;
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
        cv5 cv5Var = this.b;
        if (cv5Var == null) {
            hashCode = 0;
        } else {
            hashCode = cv5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        h77 h77Var = this.d;
        if (h77Var != null) {
            i = h77Var.hashCode();
        }
        return hashCode3 + i;
    }
}
