package defpackage;

import j$.util.Objects;
public final class jda {
    public static final jda b;
    public final n16 a;

    static {
        r39 r39Var = new r39((byte) 11);
        r39Var.b = n16.p(2, 1, 5);
        b = new jda(r39Var);
    }

    public jda(r39 r39Var) {
        this.a = (n16) r39Var.b;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof jda) && this.a.equals(((jda) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
