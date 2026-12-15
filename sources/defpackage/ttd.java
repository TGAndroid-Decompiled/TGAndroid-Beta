package defpackage;
public final class ttd extends ltd {
    public final d79 a;

    public ttd(d79 d79Var) {
        this.a = d79Var;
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
        if (obj instanceof ttd) {
            return this.a.equals(((ttd) obj).a);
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
