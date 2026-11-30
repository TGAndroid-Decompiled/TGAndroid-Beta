package defpackage;

import j$.util.Objects;
public final class pv9 extends ja {
    public final rv9 c;
    public final String d;

    public pv9(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        rv9 rv9Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || pv9.class != obj.getClass()) {
            return false;
        }
        pv9 pv9Var = (pv9) obj;
        if (this.a != pv9Var.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, pv9Var.d);
        }
        rv9 rv9Var2 = this.c;
        if (rv9Var2 == null || (rv9Var = pv9Var.c) == null || rv9Var2.d == rv9Var.d) {
            return true;
        }
        return false;
    }

    public pv9(rv9 rv9Var) {
        super(2, false);
        this.c = rv9Var;
    }

    public pv9(int i) {
        super(i, false);
        this.c = null;
    }
}
