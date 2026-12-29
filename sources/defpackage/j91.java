package defpackage;

import j$.util.Objects;
public final class j91 extends la {
    public m81 c;
    public w81 d;

    public final boolean equals(Object obj) {
        w81 w81Var;
        w81 w81Var2;
        m81 m81Var;
        m81 m81Var2;
        if (this == obj) {
            return true;
        }
        if (obj != null && j91.class == obj.getClass()) {
            j91 j91Var = (j91) obj;
            int i = this.a;
            if (i == j91Var.a) {
                if (i == 1 && (m81Var = this.c) != null && (m81Var2 = j91Var.c) != null) {
                    if (m81Var.a == m81Var2.a) {
                        return true;
                    }
                    return false;
                } else if (i == 2 && (w81Var = this.d) != null && (w81Var2 = j91Var.d) != null) {
                    return Objects.equals(w81Var.a, w81Var2.a);
                }
            }
        }
        return false;
    }
}
