package defpackage;

import java.util.Iterator;
public final class rv5 implements Iterable {
    public static final rv5 d = new rv5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public rv5(int i, int i2, int i3) {
        if (i3 != 0) {
            if (i3 != Integer.MIN_VALUE) {
                this.a = i;
                this.b = j5f.a(i, i2, i3);
                this.c = i3;
                return;
            }
            eg6.i("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        eg6.i("Step must be non-zero.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rv5) {
            if (!isEmpty() || !((rv5) obj).isEmpty()) {
                rv5 rv5Var = (rv5) obj;
                if (this.a == rv5Var.a && this.b == rv5Var.b) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.a * 31) + this.b;
    }

    public final boolean isEmpty() {
        if (this.a > this.b) {
            return true;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return new qv5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
