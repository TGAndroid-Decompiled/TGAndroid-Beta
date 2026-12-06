package defpackage;

import j$.util.Objects;
public final class u40 {
    public final or4 a;
    public final us5 b;
    public final uzb c;
    public final j47 d;

    public u40(zfa zfaVar) {
        this.a = (or4) zfaVar.a;
        this.b = (us5) zfaVar.b;
        this.c = (uzb) zfaVar.c;
        this.d = (j47) zfaVar.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof u40) {
                u40 u40Var = (u40) obj;
                if (this.a.equals(u40Var.a) && Objects.equals(this.b, u40Var.b) && this.c.equals(u40Var.c) && Objects.equals(this.d, u40Var.d)) {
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
        us5 us5Var = this.b;
        if (us5Var == null) {
            hashCode = 0;
        } else {
            hashCode = us5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        j47 j47Var = this.d;
        if (j47Var != null) {
            i = j47Var.hashCode();
        }
        return hashCode3 + i;
    }
}
