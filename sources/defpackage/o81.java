package defpackage;

import j$.util.Objects;
public final class o81 extends ka {
    public s71 c;
    public b81 d;

    public final boolean equals(Object obj) {
        b81 b81Var;
        b81 b81Var2;
        s71 s71Var;
        s71 s71Var2;
        if (this == obj) {
            return true;
        }
        if (obj != null && o81.class == obj.getClass()) {
            o81 o81Var = (o81) obj;
            int i = this.a;
            if (i == o81Var.a) {
                if (i == 1 && (s71Var = this.c) != null && (s71Var2 = o81Var.c) != null) {
                    if (s71Var.a == s71Var2.a) {
                        return true;
                    }
                    return false;
                } else if (i == 2 && (b81Var = this.d) != null && (b81Var2 = o81Var.d) != null) {
                    return Objects.equals(b81Var.a, b81Var2.a);
                }
            }
        }
        return false;
    }
}
