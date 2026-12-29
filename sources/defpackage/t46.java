package defpackage;
public final class t46 implements Comparable {
    public static final t46 b = new t46();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        t46 t46Var = (t46) obj;
        t46Var.getClass();
        return this.a - t46Var.a;
    }

    public final boolean equals(Object obj) {
        t46 t46Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof t46) {
            t46Var = (t46) obj;
        } else {
            t46Var = null;
        }
        if (t46Var != null && this.a == t46Var.a) {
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
