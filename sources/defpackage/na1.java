package defpackage;

import j$.util.Objects;
public final class na1 extends na {
    public q91 c;
    public aa1 d;

    public final boolean equals(Object obj) {
        aa1 aa1Var;
        aa1 aa1Var2;
        q91 q91Var;
        q91 q91Var2;
        if (this == obj) {
            return true;
        }
        if (obj != null && na1.class == obj.getClass()) {
            na1 na1Var = (na1) obj;
            int i = this.a;
            if (i == na1Var.a) {
                if (i == 1 && (q91Var = this.c) != null && (q91Var2 = na1Var.c) != null) {
                    if (q91Var.a == q91Var2.a) {
                        return true;
                    }
                    return false;
                } else if (i == 2 && (aa1Var = this.d) != null && (aa1Var2 = na1Var.d) != null) {
                    return Objects.equals(aa1Var.a, aa1Var2.a);
                }
            }
        }
        return false;
    }
}
