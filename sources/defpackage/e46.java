package defpackage;

import java.util.Iterator;
public final class e46 implements Iterable {
    public static final e46 d = new e46(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public e46(int i, int i2, int i3) {
        if (i3 != 0) {
            if (i3 != Integer.MIN_VALUE) {
                this.a = i;
                this.b = klf.a(i, i2, i3);
                this.c = i3;
                return;
            }
            wo6.j("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        wo6.j("Step must be non-zero.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e46) {
            if (!isEmpty() || !((e46) obj).isEmpty()) {
                e46 e46Var = (e46) obj;
                if (this.a == e46Var.a && this.b == e46Var.b) {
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
        return new d46(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
