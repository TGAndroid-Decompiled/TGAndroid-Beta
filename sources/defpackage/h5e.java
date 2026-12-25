package defpackage;
public final class h5e extends z4e {
    public final qe9 a;

    public h5e(qe9 qe9Var) {
        this.a = qe9Var;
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
        if (obj instanceof h5e) {
            return this.a.equals(((h5e) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return jz6.n("Optional.of(", this.a.toString(), ")");
    }
}
