package defpackage;

import j$.util.Objects;
public final class gz9 {
    public static final gz9 b;
    public final hs5 a;

    static {
        fx6 fx6Var = new fx6((byte) 26, false);
        fx6Var.b = hs5.p(2, 1, 5);
        b = new gz9(fx6Var);
    }

    public gz9(fx6 fx6Var) {
        this.a = (hs5) fx6Var.b;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof gz9) && this.a.equals(((gz9) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
