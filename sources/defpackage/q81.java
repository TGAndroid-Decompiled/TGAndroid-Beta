package defpackage;

import j$.util.Objects;
public final class q81 extends ka {
    public t71 c;
    public c81 d;

    public final boolean equals(Object obj) {
        c81 c81Var;
        c81 c81Var2;
        t71 t71Var;
        t71 t71Var2;
        if (this == obj) {
            return true;
        }
        if (obj != null && q81.class == obj.getClass()) {
            q81 q81Var = (q81) obj;
            int i = this.a;
            if (i == q81Var.a) {
                if (i == 1 && (t71Var = this.c) != null && (t71Var2 = q81Var.c) != null) {
                    if (t71Var.a == t71Var2.a) {
                        return true;
                    }
                    return false;
                } else if (i == 2 && (c81Var = this.d) != null && (c81Var2 = q81Var.d) != null) {
                    return Objects.equals(c81Var.a, c81Var2.a);
                }
            }
        }
        return false;
    }
}
