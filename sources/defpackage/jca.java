package defpackage;

import j$.util.Objects;
public final class jca {
    public static final jca b;
    public final j16 a;

    static {
        r29 r29Var = new r29((byte) 11);
        r29Var.b = j16.p(2, 1, 5);
        b = new jca(r29Var);
    }

    public jca(r29 r29Var) {
        this.a = (j16) r29Var.b;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof jca) && this.a.equals(((jca) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
