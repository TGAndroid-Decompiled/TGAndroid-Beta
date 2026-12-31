package defpackage;

import j$.util.Objects;
public final class p50 {
    public final qq4 a;
    public final sr5 b;
    public final zye c;
    public final k37 d;

    public p50(sca scaVar) {
        this.a = (qq4) scaVar.b;
        this.b = (sr5) scaVar.c;
        this.c = (zye) scaVar.d;
        this.d = (k37) scaVar.e;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof p50) {
                p50 p50Var = (p50) obj;
                if (this.a.equals(p50Var.a) && Objects.equals(this.b, p50Var.b) && this.c.equals(p50Var.c) && Objects.equals(this.d, p50Var.d)) {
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
        sr5 sr5Var = this.b;
        if (sr5Var == null) {
            hashCode = 0;
        } else {
            hashCode = sr5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        k37 k37Var = this.d;
        if (k37Var != null) {
            i = k37Var.hashCode();
        }
        return hashCode3 + i;
    }
}
