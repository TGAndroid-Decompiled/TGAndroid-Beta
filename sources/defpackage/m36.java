package defpackage;
public final class m36 implements Comparable {
    public static final m36 b = new m36();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        m36 m36Var = (m36) obj;
        m36Var.getClass();
        return this.a - m36Var.a;
    }

    public final boolean equals(Object obj) {
        m36 m36Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof m36) {
            m36Var = (m36) obj;
        } else {
            m36Var = null;
        }
        if (m36Var != null && this.a == m36Var.a) {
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
