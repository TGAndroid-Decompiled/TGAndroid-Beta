package defpackage;

import java.util.Iterator;
public final class dt5 implements Iterable {
    public static final dt5 d = new dt5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public dt5(int i, int i2, int i3) {
        if (i3 != 0) {
            if (i3 != Integer.MIN_VALUE) {
                this.a = i;
                this.b = sze.a(i, i2, i3);
                this.c = i3;
                return;
            }
            no5.i("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        no5.i("Step must be non-zero.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dt5) {
            if (!isEmpty() || !((dt5) obj).isEmpty()) {
                dt5 dt5Var = (dt5) obj;
                if (this.a == dt5Var.a && this.b == dt5Var.b) {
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
        return new ct5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
