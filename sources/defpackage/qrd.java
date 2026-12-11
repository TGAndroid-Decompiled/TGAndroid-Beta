package defpackage;
public final class qrd extends hrd {
    public final y59 a;

    public qrd(y59 y59Var) {
        this.a = y59Var;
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
        if (obj instanceof qrd) {
            return this.a.equals(((qrd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return ah4.y("Optional.of(", this.a.toString(), ")");
    }
}
