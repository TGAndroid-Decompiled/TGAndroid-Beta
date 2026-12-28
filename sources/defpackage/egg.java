package defpackage;
public final class egg extends vfg {
    public final m69 a;

    public egg(m69 m69Var) {
        this.a = m69Var;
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
        if (obj instanceof egg) {
            return this.a.equals(((egg) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return ss6.o("Optional.of(", this.a.toString(), ")");
    }
}
