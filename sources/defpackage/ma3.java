package defpackage;

import java.io.Serializable;
public abstract class ma3 implements Comparable, Serializable {
    public final Comparable a;

    public ma3(Comparable comparable) {
        this.a = comparable;
    }

    @Override
    public int compareTo(ma3 ma3Var) {
        if (ma3Var == ka3.d) {
            return 1;
        }
        if (ma3Var == ka3.c) {
            return -1;
        }
        Comparable comparable = ma3Var.a;
        int i = bk9.c;
        int compareTo = this.a.compareTo(comparable);
        if (compareTo != 0) {
            return compareTo;
        }
        return Boolean.compare(this instanceof la3, ma3Var instanceof la3);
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
        int i = bk9.c;
        if (this.a.compareTo(comparable) < 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ma3) {
            try {
                if (compareTo((ma3) obj) == 0) {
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
