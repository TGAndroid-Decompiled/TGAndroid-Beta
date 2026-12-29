package defpackage;

import j$.util.Objects;
public final class e5a {
    public static final e5a b;
    public final rv5 a;

    static {
        xa8 xa8Var = new xa8((byte) 20, false);
        xa8Var.b = rv5.p(2, 1, 5);
        b = new e5a(xa8Var);
    }

    public e5a(xa8 xa8Var) {
        this.a = (rv5) xa8Var.b;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof e5a) && this.a.equals(((e5a) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
