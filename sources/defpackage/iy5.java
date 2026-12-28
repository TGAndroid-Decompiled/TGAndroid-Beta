package defpackage;

import java.util.Iterator;
public final class iy5 implements Iterable {
    public static final iy5 d = new iy5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public iy5(int i, int i2, int i3) {
        if (i3 != 0) {
            if (i3 != Integer.MIN_VALUE) {
                this.a = i;
                this.b = nvh.a(i, i2, i3);
                this.c = i3;
                return;
            }
            ji6.l("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        ji6.l("Step must be non-zero.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof iy5) {
            if (!isEmpty() || !((iy5) obj).isEmpty()) {
                iy5 iy5Var = (iy5) obj;
                if (this.a == iy5Var.a && this.b == iy5Var.b) {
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
        return new hy5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
