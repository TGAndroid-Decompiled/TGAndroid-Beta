package defpackage;
public final class org extends grg {
    public final w29 a;

    public org(w29 w29Var) {
        this.a = w29Var;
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
        if (obj instanceof org) {
            return this.a.equals(((org) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return zo6.o("Optional.of(", this.a.toString(), ")");
    }
}
