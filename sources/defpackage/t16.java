package defpackage;
public final class t16 implements Comparable {
    public static final t16 b = new t16();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        t16 t16Var = (t16) obj;
        t16Var.getClass();
        return this.a - t16Var.a;
    }

    public final boolean equals(Object obj) {
        t16 t16Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof t16) {
            t16Var = (t16) obj;
        } else {
            t16Var = null;
        }
        if (t16Var != null && this.a == t16Var.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
