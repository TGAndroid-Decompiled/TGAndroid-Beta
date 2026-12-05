package defpackage;

import j$.util.Objects;
public final class p40 {
    public final mr4 a;
    public final ns5 b;
    public final nzb c;
    public final d47 d;

    public p40(ofa ofaVar) {
        this.a = (mr4) ofaVar.a;
        this.b = (ns5) ofaVar.b;
        this.c = (nzb) ofaVar.c;
        this.d = (d47) ofaVar.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof p40) {
                p40 p40Var = (p40) obj;
                if (this.a.equals(p40Var.a) && Objects.equals(this.b, p40Var.b) && this.c.equals(p40Var.c) && Objects.equals(this.d, p40Var.d)) {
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
        ns5 ns5Var = this.b;
        if (ns5Var == null) {
            hashCode = 0;
        } else {
            hashCode = ns5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        d47 d47Var = this.d;
        if (d47Var != null) {
            i = d47Var.hashCode();
        }
        return hashCode3 + i;
    }
}
