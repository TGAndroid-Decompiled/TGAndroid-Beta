package defpackage;

import j$.util.Objects;
public final class d4a {
    public static final d4a b;
    public final lv5 a;

    static {
        a09 a09Var = new a09((byte) 10);
        a09Var.b = lv5.p(2, 1, 5);
        b = new d4a(a09Var);
    }

    public d4a(a09 a09Var) {
        this.a = (lv5) a09Var.b;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof d4a) && this.a.equals(((d4a) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
