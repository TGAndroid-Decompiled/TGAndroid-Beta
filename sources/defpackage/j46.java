package defpackage;
public final class j46 implements Comparable {
    public static final j46 b = new j46();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        j46 j46Var = (j46) obj;
        j46Var.getClass();
        return this.a - j46Var.a;
    }

    public final boolean equals(Object obj) {
        j46 j46Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof j46) {
            j46Var = (j46) obj;
        } else {
            j46Var = null;
        }
        if (j46Var != null && this.a == j46Var.a) {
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
