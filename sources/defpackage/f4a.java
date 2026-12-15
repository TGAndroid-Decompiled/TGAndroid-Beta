package defpackage;

import j$.util.Objects;
public final class f4a {
    public static final f4a b;
    public final nv5 a;

    static {
        c09 c09Var = new c09((byte) 10);
        c09Var.b = nv5.p(2, 1, 5);
        b = new f4a(c09Var);
    }

    public f4a(c09 c09Var) {
        this.a = (nv5) c09Var.b;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof f4a) && this.a.equals(((f4a) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
