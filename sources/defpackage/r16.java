package defpackage;
public final class r16 implements Comparable {
    public static final r16 b = new r16();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        r16 r16Var = (r16) obj;
        r16Var.getClass();
        return this.a - r16Var.a;
    }

    public final boolean equals(Object obj) {
        r16 r16Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof r16) {
            r16Var = (r16) obj;
        } else {
            r16Var = null;
        }
        if (r16Var != null && this.a == r16Var.a) {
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
