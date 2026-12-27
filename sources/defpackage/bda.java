package defpackage;

import j$.util.Objects;
public final class bda {
    public static final bda b;
    public final f16 a;

    static {
        zl8 zl8Var = new zl8((byte) 17);
        zl8Var.b = f16.p(2, 1, 5);
        b = new bda(zl8Var);
    }

    public bda(zl8 zl8Var) {
        this.a = (f16) zl8Var.b;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof bda) && this.a.equals(((bda) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
