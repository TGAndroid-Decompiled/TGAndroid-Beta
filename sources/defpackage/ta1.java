package defpackage;

import j$.util.Objects;
public final class ta1 extends na {
    public w91 c;
    public ga1 d;

    public final boolean equals(Object obj) {
        ga1 ga1Var;
        ga1 ga1Var2;
        w91 w91Var;
        w91 w91Var2;
        if (this == obj) {
            return true;
        }
        if (obj != null && ta1.class == obj.getClass()) {
            ta1 ta1Var = (ta1) obj;
            int i = this.a;
            if (i == ta1Var.a) {
                if (i == 1 && (w91Var = this.c) != null && (w91Var2 = ta1Var.c) != null) {
                    if (w91Var.a == w91Var2.a) {
                        return true;
                    }
                    return false;
                } else if (i == 2 && (ga1Var = this.d) != null && (ga1Var2 = ta1Var.d) != null) {
                    return Objects.equals(ga1Var.a, ga1Var2.a);
                }
            }
        }
        return false;
    }
}
