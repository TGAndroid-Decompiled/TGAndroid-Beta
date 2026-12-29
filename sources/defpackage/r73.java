package defpackage;

import java.io.Serializable;
public abstract class r73 implements Comparable, Serializable {
    public final Comparable a;

    public r73(Comparable comparable) {
        this.a = comparable;
    }

    @Override
    public int compareTo(r73 r73Var) {
        if (r73Var == p73.d) {
            return 1;
        }
        if (r73Var == p73.c) {
            return -1;
        }
        Comparable comparable = r73Var.a;
        int i = tc9.c;
        int compareTo = this.a.compareTo(comparable);
        if (compareTo != 0) {
            return compareTo;
        }
        return Boolean.compare(this instanceof q73, r73Var instanceof q73);
    }

    public void b(StringBuilder sb) {
        sb.append('(');
        sb.append(this.a);
    }

    public void c(StringBuilder sb) {
        sb.append(this.a);
        sb.append(']');
    }

    public Comparable d() {
        return this.a;
    }

    public boolean e(Comparable comparable) {
        int i = tc9.c;
        if (this.a.compareTo(comparable) < 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r73) {
            try {
                if (compareTo((r73) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public int hashCode() {
        return ~this.a.hashCode();
    }
}
