package defpackage;
public final class rtd extends jtd {
    public final c79 a;

    public rtd(c79 c79Var) {
        this.a = c79Var;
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
        if (obj instanceof rtd) {
            return this.a.equals(((rtd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return io4.x("Optional.of(", this.a.toString(), ")");
    }
}
