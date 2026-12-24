package defpackage;
public final class exd extends wwd {
    public final z89 a;

    public exd(z89 z89Var) {
        this.a = z89Var;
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
        if (obj instanceof exd) {
            return this.a.equals(((exd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return ho4.x("Optional.of(", this.a.toString(), ")");
    }
}
