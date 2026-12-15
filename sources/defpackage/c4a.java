package defpackage;

import j$.util.Objects;
public final class c4a {
    public static final c4a b;
    public final kv5 a;

    static {
        zz8 zz8Var = new zz8((byte) 10);
        zz8Var.b = kv5.p(2, 1, 5);
        b = new c4a(zz8Var);
    }

    public c4a(zz8 zz8Var) {
        this.a = (kv5) zz8Var.b;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof c4a) && this.a.equals(((c4a) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
