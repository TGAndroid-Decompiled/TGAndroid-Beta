package defpackage;
public final class sz5 implements Comparable {
    public static final sz5 b = new sz5();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        sz5 sz5Var = (sz5) obj;
        sz5Var.getClass();
        return this.a - sz5Var.a;
    }

    public final boolean equals(Object obj) {
        sz5 sz5Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof sz5) {
            sz5Var = (sz5) obj;
        } else {
            sz5Var = null;
        }
        if (sz5Var != null && this.a == sz5Var.a) {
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
