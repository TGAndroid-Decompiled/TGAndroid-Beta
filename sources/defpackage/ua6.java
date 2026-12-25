package defpackage;
public final class ua6 implements Comparable {
    public static final ua6 b = new ua6();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        ua6 ua6Var = (ua6) obj;
        ua6Var.getClass();
        return this.a - ua6Var.a;
    }

    public final boolean equals(Object obj) {
        ua6 ua6Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof ua6) {
            ua6Var = (ua6) obj;
        } else {
            ua6Var = null;
        }
        if (ua6Var != null && this.a == ua6Var.a) {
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
