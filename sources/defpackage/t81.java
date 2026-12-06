package defpackage;

import j$.util.Objects;
public final class t81 extends ma {
    public x71 c;
    public g81 d;

    public final boolean equals(Object obj) {
        g81 g81Var;
        g81 g81Var2;
        x71 x71Var;
        x71 x71Var2;
        if (this == obj) {
            return true;
        }
        if (obj != null && t81.class == obj.getClass()) {
            t81 t81Var = (t81) obj;
            int i = this.a;
            if (i == t81Var.a) {
                if (i == 1 && (x71Var = this.c) != null && (x71Var2 = t81Var.c) != null) {
                    if (x71Var.a == x71Var2.a) {
                        return true;
                    }
                    return false;
                } else if (i == 2 && (g81Var = this.d) != null && (g81Var2 = t81Var.d) != null) {
                    return Objects.equals(g81Var.a, g81Var2.a);
                }
            }
        }
        return false;
    }
}
