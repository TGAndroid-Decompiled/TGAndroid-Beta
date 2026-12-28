package defpackage;
public final class s46 implements Comparable {
    public static final s46 b = new s46();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        s46 s46Var = (s46) obj;
        s46Var.getClass();
        return this.a - s46Var.a;
    }

    public final boolean equals(Object obj) {
        s46 s46Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof s46) {
            s46Var = (s46) obj;
        } else {
            s46Var = null;
        }
        if (s46Var != null && this.a == s46Var.a) {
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
