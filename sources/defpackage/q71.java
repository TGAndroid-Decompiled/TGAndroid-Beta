package defpackage;

import j$.util.Objects;
public final class q71 extends ja {
    public u61 c;
    public d71 d;

    public final boolean equals(Object obj) {
        d71 d71Var;
        d71 d71Var2;
        u61 u61Var;
        u61 u61Var2;
        if (this == obj) {
            return true;
        }
        if (obj != null && q71.class == obj.getClass()) {
            q71 q71Var = (q71) obj;
            int i = this.a;
            if (i == q71Var.a) {
                if (i == 1 && (u61Var = this.c) != null && (u61Var2 = q71Var.c) != null) {
                    if (u61Var.a == u61Var2.a) {
                        return true;
                    }
                    return false;
                } else if (i == 2 && (d71Var = this.d) != null && (d71Var2 = q71Var.d) != null) {
                    return Objects.equals(d71Var.a, d71Var2.a);
                }
            }
        }
        return false;
    }
}
