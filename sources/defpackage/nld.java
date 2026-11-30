package defpackage;
public final class nld extends fld {
    public final e09 a;

    public nld(e09 e09Var) {
        this.a = e09Var;
    }

    @Override
    public final Object a() {
        return this.a;
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nld) {
            return this.a.equals(((nld) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return me4.y("Optional.of(", this.a.toString(), ")");
    }
}
