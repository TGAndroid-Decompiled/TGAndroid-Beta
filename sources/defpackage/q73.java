package defpackage;

import java.io.Serializable;
public abstract class q73 implements Comparable, Serializable {
    public final Comparable a;

    public q73(Comparable comparable) {
        this.a = comparable;
    }

    @Override
    public int compareTo(q73 q73Var) {
        if (q73Var == o73.d) {
            return 1;
        }
        if (q73Var == o73.c) {
            return -1;
        }
        Comparable comparable = q73Var.a;
        int i = ab9.c;
        int compareTo = this.a.compareTo(comparable);
        if (compareTo != 0) {
            return compareTo;
        }
        return Boolean.compare(this instanceof p73, q73Var instanceof p73);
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
        int i = ab9.c;
        if (this.a.compareTo(comparable) < 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q73) {
            try {
                if (compareTo((q73) obj) == 0) {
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
