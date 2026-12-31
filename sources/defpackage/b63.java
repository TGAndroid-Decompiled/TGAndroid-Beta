package defpackage;

import java.io.Serializable;
public abstract class b63 implements Comparable, Serializable {
    public final Comparable a;

    public b63(Comparable comparable) {
        this.a = comparable;
    }

    @Override
    public int compareTo(b63 b63Var) {
        if (b63Var == z53.d) {
            return 1;
        }
        if (b63Var == z53.c) {
            return -1;
        }
        Comparable comparable = b63Var.a;
        int i = l79.c;
        int compareTo = this.a.compareTo(comparable);
        if (compareTo != 0) {
            return compareTo;
        }
        return Boolean.compare(this instanceof a63, b63Var instanceof a63);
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
        int i = l79.c;
        if (this.a.compareTo(comparable) < 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b63) {
            try {
                if (compareTo((b63) obj) == 0) {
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
