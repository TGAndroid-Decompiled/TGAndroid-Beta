package defpackage;

import j$.util.Objects;
public final class j3a {
    public static final j3a b;
    public final pv5 a;

    static {
        f98 f98Var = new f98((byte) 20, false);
        f98Var.b = pv5.p(2, 1, 5);
        b = new j3a(f98Var);
    }

    public j3a(f98 f98Var) {
        this.a = (pv5) f98Var.b;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof j3a) && this.a.equals(((j3a) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
