package defpackage;

import java.util.Iterator;
public final class is5 implements Iterable {
    public static final is5 d = new is5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public is5(int i, int i2, int i3) {
        if (i3 != 0) {
            if (i3 != Integer.MIN_VALUE) {
                this.a = i;
                this.b = gze.a(i, i2, i3);
                this.c = i3;
                return;
            }
            kr5.i("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        kr5.i("Step must be non-zero.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof is5) {
            if (!isEmpty() || !((is5) obj).isEmpty()) {
                is5 is5Var = (is5) obj;
                if (this.a == is5Var.a && this.b == is5Var.b) {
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
        return new hs5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
