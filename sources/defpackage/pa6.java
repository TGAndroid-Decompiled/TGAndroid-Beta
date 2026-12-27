package defpackage;
public final class pa6 implements Comparable {
    public static final pa6 b = new pa6();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        pa6 pa6Var = (pa6) obj;
        pa6Var.getClass();
        return this.a - pa6Var.a;
    }

    public final boolean equals(Object obj) {
        pa6 pa6Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof pa6) {
            pa6Var = (pa6) obj;
        } else {
            pa6Var = null;
        }
        if (pa6Var != null && this.a == pa6Var.a) {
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
