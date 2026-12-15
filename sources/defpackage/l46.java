package defpackage;
public final class l46 implements Comparable {
    public static final l46 b = new l46();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        l46 l46Var = (l46) obj;
        l46Var.getClass();
        return this.a - l46Var.a;
    }

    public final boolean equals(Object obj) {
        l46 l46Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof l46) {
            l46Var = (l46) obj;
        } else {
            l46Var = null;
        }
        if (l46Var != null && this.a == l46Var.a) {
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
