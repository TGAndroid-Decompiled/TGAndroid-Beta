package defpackage;
public final class i46 implements Comparable {
    public static final i46 b = new i46();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        i46 i46Var = (i46) obj;
        i46Var.getClass();
        return this.a - i46Var.a;
    }

    public final boolean equals(Object obj) {
        i46 i46Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof i46) {
            i46Var = (i46) obj;
        } else {
            i46Var = null;
        }
        if (i46Var != null && this.a == i46Var.a) {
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
