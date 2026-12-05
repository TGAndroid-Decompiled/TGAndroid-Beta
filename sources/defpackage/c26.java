package defpackage;
public final class c26 implements Comparable {
    public static final c26 b = new c26();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        c26 c26Var = (c26) obj;
        c26Var.getClass();
        return this.a - c26Var.a;
    }

    public final boolean equals(Object obj) {
        c26 c26Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof c26) {
            c26Var = (c26) obj;
        } else {
            c26Var = null;
        }
        if (c26Var != null && this.a == c26Var.a) {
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
