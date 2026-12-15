package defpackage;

import j$.util.Objects;
public final class c91 extends na {
    public f81 c;
    public o81 d;

    public final boolean equals(Object obj) {
        o81 o81Var;
        o81 o81Var2;
        f81 f81Var;
        f81 f81Var2;
        if (this == obj) {
            return true;
        }
        if (obj != null && c91.class == obj.getClass()) {
            c91 c91Var = (c91) obj;
            int i = this.a;
            if (i == c91Var.a) {
                if (i == 1 && (f81Var = this.c) != null && (f81Var2 = c91Var.c) != null) {
                    if (f81Var.a == f81Var2.a) {
                        return true;
                    }
                    return false;
                } else if (i == 2 && (o81Var = this.d) != null && (o81Var2 = c91Var.d) != null) {
                    return Objects.equals(o81Var.a, o81Var2.a);
                }
            }
        }
        return false;
    }
}
