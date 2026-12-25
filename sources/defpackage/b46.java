package defpackage;

import java.util.Iterator;
public final class b46 implements Iterable {
    public static final b46 d = new b46(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public b46(int i, int i2, int i3) {
        if (i3 != 0) {
            if (i3 != Integer.MIN_VALUE) {
                this.a = i;
                this.b = ckf.a(i, i2, i3);
                this.c = i3;
                return;
            }
            to6.k("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        to6.k("Step must be non-zero.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b46) {
            if (!isEmpty() || !((b46) obj).isEmpty()) {
                b46 b46Var = (b46) obj;
                if (this.a == b46Var.a && this.b == b46Var.b) {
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
        return new a46(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
