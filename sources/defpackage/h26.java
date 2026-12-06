package defpackage;
public final class h26 implements Comparable {
    public static final h26 b = new h26();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        h26 h26Var = (h26) obj;
        h26Var.getClass();
        return this.a - h26Var.a;
    }

    public final boolean equals(Object obj) {
        h26 h26Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof h26) {
            h26Var = (h26) obj;
        } else {
            h26Var = null;
        }
        if (h26Var != null && this.a == h26Var.a) {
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
