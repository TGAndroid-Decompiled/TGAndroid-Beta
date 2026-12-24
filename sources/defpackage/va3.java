package defpackage;

import java.io.Serializable;
public abstract class va3 implements Comparable, Serializable {
    public final Comparable a;

    public va3(Comparable comparable) {
        this.a = comparable;
    }

    @Override
    public int compareTo(va3 va3Var) {
        if (va3Var == ta3.d) {
            return 1;
        }
        if (va3Var == ta3.c) {
            return -1;
        }
        Comparable comparable = va3Var.a;
        int i = gk9.c;
        int compareTo = this.a.compareTo(comparable);
        if (compareTo != 0) {
            return compareTo;
        }
        return Boolean.compare(this instanceof ua3, va3Var instanceof ua3);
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
        int i = gk9.c;
        if (this.a.compareTo(comparable) < 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof va3) {
            try {
                if (compareTo((va3) obj) == 0) {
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
