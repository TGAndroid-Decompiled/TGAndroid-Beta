package defpackage;
public final class htd extends zsd {
    public final z69 a;

    public htd(z69 z69Var) {
        this.a = z69Var;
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
        if (obj instanceof htd) {
            return this.a.equals(((htd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return go4.x("Optional.of(", this.a.toString(), ")");
    }
}
