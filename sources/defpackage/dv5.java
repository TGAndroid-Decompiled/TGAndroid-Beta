package defpackage;

import java.util.Iterator;
public final class dv5 implements Iterable {
    public static final dv5 d = new dv5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public dv5(int i, int i2, int i3) {
        if (i3 != 0) {
            if (i3 != Integer.MIN_VALUE) {
                this.a = i;
                this.b = c3f.a(i, i2, i3);
                this.c = i3;
                return;
            }
            of6.i("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        of6.i("Step must be non-zero.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dv5) {
            if (!isEmpty() || !((dv5) obj).isEmpty()) {
                dv5 dv5Var = (dv5) obj;
                if (this.a == dv5Var.a && this.b == dv5Var.b) {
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
        return new cv5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
