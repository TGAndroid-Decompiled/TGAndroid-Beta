package defpackage;
public final class b4e extends t3e {
    public final xd9 a;

    public b4e(xd9 xd9Var) {
        this.a = xd9Var;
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
        if (obj instanceof b4e) {
            return this.a.equals(((b4e) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return ny6.m("Optional.of(", this.a.toString(), ")");
    }
}
