package defpackage;

import j$.util.Objects;
public final class b40 {
    public final jq4 a;
    public final kr5 b;
    public final zwb c;
    public final y27 d;

    public b40(oda odaVar) {
        this.a = (jq4) odaVar.a;
        this.b = (kr5) odaVar.b;
        this.c = (zwb) odaVar.c;
        this.d = (y27) odaVar.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b40) {
                b40 b40Var = (b40) obj;
                if (this.a.equals(b40Var.a) && Objects.equals(this.b, b40Var.b) && this.c.equals(b40Var.c) && Objects.equals(this.d, b40Var.d)) {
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
        kr5 kr5Var = this.b;
        if (kr5Var == null) {
            hashCode = 0;
        } else {
            hashCode = kr5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        y27 y27Var = this.d;
        if (y27Var != null) {
            i = y27Var.hashCode();
        }
        return hashCode3 + i;
    }
}
