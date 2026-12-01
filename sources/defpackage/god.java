package defpackage;
public final class god extends ynd {
    public final n29 a;

    public god(n29 n29Var) {
        this.a = n29Var;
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
        if (obj instanceof god) {
            return this.a.equals(((god) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return rw6.o("Optional.of(", this.a.toString(), ")");
    }
}
