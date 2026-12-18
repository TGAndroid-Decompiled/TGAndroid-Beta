package defpackage;

import j$.util.Objects;
public final class l50 {
    public final ew4 a;
    public final rz5 b;
    public final uac c;
    public final sb7 d;

    public l50(zpa zpaVar) {
        this.a = (ew4) zpaVar.b;
        this.b = (rz5) zpaVar.c;
        this.c = (uac) zpaVar.d;
        this.d = (sb7) zpaVar.e;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof l50) {
                l50 l50Var = (l50) obj;
                if (this.a.equals(l50Var.a) && Objects.equals(this.b, l50Var.b) && this.c.equals(l50Var.c) && Objects.equals(this.d, l50Var.d)) {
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
        rz5 rz5Var = this.b;
        if (rz5Var == null) {
            hashCode = 0;
        } else {
            hashCode = rz5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        sb7 sb7Var = this.d;
        if (sb7Var != null) {
            i = sb7Var.hashCode();
        }
        return hashCode3 + i;
    }
}
