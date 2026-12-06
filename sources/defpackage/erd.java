package defpackage;
public final class erd extends vqd {
    public final z49 a;

    public erd(z49 z49Var) {
        this.a = z49Var;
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
        if (obj instanceof erd) {
            return this.a.equals(((erd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return xg4.y("Optional.of(", this.a.toString(), ")");
    }
}
