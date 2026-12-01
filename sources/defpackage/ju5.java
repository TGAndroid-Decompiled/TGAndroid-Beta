package defpackage;

import java.util.Iterator;
public final class ju5 implements Iterable {
    public static final ju5 d = new ju5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public ju5(int i, int i2, int i3) {
        if (i3 != 0) {
            if (i3 != Integer.MIN_VALUE) {
                this.a = i;
                this.b = d2f.a(i, i2, i3);
                this.c = i3;
                return;
            }
            ue6.j("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        ue6.j("Step must be non-zero.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ju5) {
            if (!isEmpty() || !((ju5) obj).isEmpty()) {
                ju5 ju5Var = (ju5) obj;
                if (this.a == ju5Var.a && this.b == ju5Var.b) {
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
        return new iu5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
