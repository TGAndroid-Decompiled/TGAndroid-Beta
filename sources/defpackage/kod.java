package defpackage;
public final class kod extends cod {
    public final r29 a;

    public kod(r29 r29Var) {
        this.a = r29Var;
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
        if (obj instanceof kod) {
            return this.a.equals(((kod) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return rw6.o("Optional.of(", this.a.toString(), ")");
    }
}
