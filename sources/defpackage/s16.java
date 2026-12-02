package defpackage;
public final class s16 implements Comparable {
    public static final s16 b = new s16();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        s16 s16Var = (s16) obj;
        s16Var.getClass();
        return this.a - s16Var.a;
    }

    public final boolean equals(Object obj) {
        s16 s16Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof s16) {
            s16Var = (s16) obj;
        } else {
            s16Var = null;
        }
        if (s16Var != null && this.a == s16Var.a) {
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
