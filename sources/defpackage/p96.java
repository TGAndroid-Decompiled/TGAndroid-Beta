package defpackage;
public final class p96 implements Comparable {
    public static final p96 b = new p96();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        p96 p96Var = (p96) obj;
        p96Var.getClass();
        return this.a - p96Var.a;
    }

    public final boolean equals(Object obj) {
        p96 p96Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof p96) {
            p96Var = (p96) obj;
        } else {
            p96Var = null;
        }
        if (p96Var != null && this.a == p96Var.a) {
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
