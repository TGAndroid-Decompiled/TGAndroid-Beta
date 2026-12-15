package defpackage;
public final class vtd extends ntd {
    public final f79 a;

    public vtd(f79 f79Var) {
        this.a = f79Var;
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
        if (obj instanceof vtd) {
            return this.a.equals(((vtd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return jo4.x("Optional.of(", this.a.toString(), ")");
    }
}
