package defpackage;
public final class jod extends bod {
    public final q29 a;

    public jod(q29 q29Var) {
        this.a = q29Var;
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
        if (obj instanceof jod) {
            return this.a.equals(((jod) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return sw6.o("Optional.of(", this.a.toString(), ")");
    }
}
