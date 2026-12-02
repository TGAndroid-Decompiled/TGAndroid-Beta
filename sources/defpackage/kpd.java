package defpackage;
public final class kpd extends cpd {
    public final i39 a;

    public kpd(i39 i39Var) {
        this.a = i39Var;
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
        if (obj instanceof kpd) {
            return this.a.equals(((kpd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return jg4.y("Optional.of(", this.a.toString(), ")");
    }
}
