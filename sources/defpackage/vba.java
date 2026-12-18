package defpackage;

import j$.util.Objects;
public final class vba {
    public static final vba b;
    public final g06 a;

    static {
        d99 d99Var = new d99((byte) 9);
        d99Var.b = g06.p(2, 1, 5);
        b = new vba(d99Var);
    }

    public vba(d99 d99Var) {
        this.a = (g06) d99Var.b;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof vba) && this.a.equals(((vba) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
