package defpackage;

import j$.util.Objects;
public final class i91 extends la {
    public l81 c;
    public v81 d;

    public final boolean equals(Object obj) {
        v81 v81Var;
        v81 v81Var2;
        l81 l81Var;
        l81 l81Var2;
        if (this == obj) {
            return true;
        }
        if (obj != null && i91.class == obj.getClass()) {
            i91 i91Var = (i91) obj;
            int i = this.a;
            if (i == i91Var.a) {
                if (i == 1 && (l81Var = this.c) != null && (l81Var2 = i91Var.c) != null) {
                    if (l81Var.a == l81Var2.a) {
                        return true;
                    }
                    return false;
                } else if (i == 2 && (v81Var = this.d) != null && (v81Var2 = i91Var.d) != null) {
                    return Objects.equals(v81Var.a, v81Var2.a);
                }
            }
        }
        return false;
    }
}
