package defpackage;
public final class a06 implements Comparable {
    public static final a06 b = new a06();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        a06 a06Var = (a06) obj;
        a06Var.getClass();
        return this.a - a06Var.a;
    }

    public final boolean equals(Object obj) {
        a06 a06Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof a06) {
            a06Var = (a06) obj;
        } else {
            a06Var = null;
        }
        if (a06Var != null && this.a == a06Var.a) {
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
