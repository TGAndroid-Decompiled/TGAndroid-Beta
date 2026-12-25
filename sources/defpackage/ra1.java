package defpackage;

import j$.util.Objects;
public final class ra1 extends na {
    public u91 c;
    public ea1 d;

    public final boolean equals(Object obj) {
        ea1 ea1Var;
        ea1 ea1Var2;
        u91 u91Var;
        u91 u91Var2;
        if (this == obj) {
            return true;
        }
        if (obj != null && ra1.class == obj.getClass()) {
            ra1 ra1Var = (ra1) obj;
            int i = this.a;
            if (i == ra1Var.a) {
                if (i == 1 && (u91Var = this.c) != null && (u91Var2 = ra1Var.c) != null) {
                    if (u91Var.a == u91Var2.a) {
                        return true;
                    }
                    return false;
                } else if (i == 2 && (ea1Var = this.d) != null && (ea1Var2 = ra1Var.d) != null) {
                    return Objects.equals(ea1Var.a, ea1Var2.a);
                }
            }
        }
        return false;
    }
}
