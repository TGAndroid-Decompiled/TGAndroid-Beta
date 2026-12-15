package defpackage;

import java.util.Iterator;
public final class sx5 implements Iterable {
    public static final sx5 d = new sx5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public sx5(int i, int i2, int i3) {
        if (i3 != 0) {
            if (i3 != Integer.MIN_VALUE) {
                this.a = i;
                this.b = c8f.a(i, i2, i3);
                this.c = i3;
                return;
            }
            hi6.j("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        hi6.j("Step must be non-zero.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sx5) {
            if (!isEmpty() || !((sx5) obj).isEmpty()) {
                sx5 sx5Var = (sx5) obj;
                if (this.a == sx5Var.a && this.b == sx5Var.b) {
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
        return new rx5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
