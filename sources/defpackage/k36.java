package defpackage;
public final class k36 implements Comparable {
    public static final k36 b = new k36();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        k36 k36Var = (k36) obj;
        k36Var.getClass();
        return this.a - k36Var.a;
    }

    public final boolean equals(Object obj) {
        k36 k36Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof k36) {
            k36Var = (k36) obj;
        } else {
            k36Var = null;
        }
        if (k36Var != null && this.a == k36Var.a) {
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
