package defpackage;
public final class q6e extends i6e {
    public final pf9 a;

    public q6e(pf9 pf9Var) {
        this.a = pf9Var;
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
        if (obj instanceof q6e) {
            return this.a.equals(((q6e) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return yz6.m("Optional.of(", this.a.toString(), ")");
    }
}
