package defpackage;

import java.io.Serializable;
public abstract class ta3 implements Comparable, Serializable {
    public final Comparable a;

    public ta3(Comparable comparable) {
        this.a = comparable;
    }

    @Override
    public int compareTo(ta3 ta3Var) {
        if (ta3Var == ra3.d) {
            return 1;
        }
        if (ta3Var == ra3.c) {
            return -1;
        }
        Comparable comparable = ta3Var.a;
        int i = gj9.c;
        int compareTo = this.a.compareTo(comparable);
        if (compareTo != 0) {
            return compareTo;
        }
        return Boolean.compare(this instanceof sa3, ta3Var instanceof sa3);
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
        int i = gj9.c;
        if (this.a.compareTo(comparable) < 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ta3) {
            try {
                if (compareTo((ta3) obj) == 0) {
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
