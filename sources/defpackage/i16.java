package defpackage;
public final class i16 implements Comparable {
    public static final i16 b = new i16();
    public final int a = 131594;

    @Override
    public final int compareTo(Object obj) {
        i16 i16Var = (i16) obj;
        i16Var.getClass();
        return this.a - i16Var.a;
    }

    public final boolean equals(Object obj) {
        i16 i16Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof i16) {
            i16Var = (i16) obj;
        } else {
            i16Var = null;
        }
        if (i16Var != null && this.a == i16Var.a) {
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
