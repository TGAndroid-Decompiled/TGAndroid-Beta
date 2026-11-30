package defpackage;
public final class fnd extends xmd {
    public final n19 a;

    public fnd(n19 n19Var) {
        this.a = n19Var;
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
        if (obj instanceof fnd) {
            return this.a.equals(((fnd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return uv6.o("Optional.of(", this.a.toString(), ")");
    }
}
