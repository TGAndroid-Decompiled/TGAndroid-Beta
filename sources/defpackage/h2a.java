package defpackage;

import j$.util.Objects;
public final class h2a {
    public static final h2a b;
    public final kt5 a;

    static {
        he9 he9Var = new he9((byte) 6);
        he9Var.b = kt5.p(2, 1, 5);
        b = new h2a(he9Var);
    }

    public h2a(he9 he9Var) {
        this.a = (kt5) he9Var.b;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof h2a) && this.a.equals(((h2a) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
