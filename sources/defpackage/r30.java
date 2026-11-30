package defpackage;

import j$.util.Objects;
public final class r30 {
    public final ip4 a;
    public final kp5 b;
    public final qub c;
    public final z07 d;

    public r30(hba hbaVar) {
        this.a = (ip4) hbaVar.a;
        this.b = (kp5) hbaVar.b;
        this.c = (qub) hbaVar.c;
        this.d = (z07) hbaVar.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof r30) {
                r30 r30Var = (r30) obj;
                if (this.a.equals(r30Var.a) && Objects.equals(this.b, r30Var.b) && this.c.equals(r30Var.c) && Objects.equals(this.d, r30Var.d)) {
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
        kp5 kp5Var = this.b;
        if (kp5Var == null) {
            hashCode = 0;
        } else {
            hashCode = kp5Var.hashCode();
        }
        int hashCode3 = (this.c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31;
        z07 z07Var = this.d;
        if (z07Var != null) {
            i = z07Var.hashCode();
        }
        return hashCode3 + i;
    }
}
