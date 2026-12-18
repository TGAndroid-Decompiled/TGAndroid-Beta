package defpackage;

import java.io.Serializable;
public abstract class r93 implements Comparable, Serializable {
    public final Comparable a;

    public r93(Comparable comparable) {
        this.a = comparable;
    }

    @Override
    public int compareTo(r93 r93Var) {
        if (r93Var == p93.d) {
            return 1;
        }
        if (r93Var == p93.c) {
            return -1;
        }
        Comparable comparable = r93Var.a;
        int i = mi9.c;
        int compareTo = this.a.compareTo(comparable);
        if (compareTo != 0) {
            return compareTo;
        }
        return Boolean.compare(this instanceof q93, r93Var instanceof q93);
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
        int i = mi9.c;
        if (this.a.compareTo(comparable) < 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r93) {
            try {
                if (compareTo((r93) obj) == 0) {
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
