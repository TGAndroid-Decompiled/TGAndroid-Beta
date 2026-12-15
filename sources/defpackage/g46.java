package defpackage;
public final class g46 implements Comparable {
    public static final g46 b = new g46();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        g46 g46Var = (g46) obj;
        g46Var.getClass();
        return this.a - g46Var.a;
    }

    public final boolean equals(Object obj) {
        g46 g46Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof g46) {
            g46Var = (g46) obj;
        } else {
            g46Var = null;
        }
        if (g46Var != null && this.a == g46Var.a) {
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
