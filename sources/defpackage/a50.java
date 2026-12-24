package defpackage;

import j$.util.Objects;
public final class a50 {
    public final is4 a;
    public final hv5 b;
    public final y4c c;
    public final f77 d;

    public a50(yja yjaVar) {
        this.a = (is4) yjaVar.b;
        this.b = (hv5) yjaVar.c;
        this.c = (y4c) yjaVar.d;
        this.d = (f77) yjaVar.e;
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
        hv5 hv5Var = this.b;
        if (hv5Var == null) {
            hashCode = 0;
        } else {
            hashCode = hv5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        f77 f77Var = this.d;
        if (f77Var != null) {
            i = f77Var.hashCode();
        }
        return hashCode3 + i;
    }
}
