package defpackage;

import java.util.Iterator;
public final class ln1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new ln1((char) 1, (char) 0);
    }

    public ln1(char c, char c2) {
        this.a = c;
        this.b = (char) ckf.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ln1) {
            char c = this.a;
            char c2 = this.b;
            if (n46.b(c, c2) > 0) {
                ln1 ln1Var = (ln1) obj;
                if (n46.b(ln1Var.a, ln1Var.b) > 0) {
                    return true;
                }
            }
            ln1 ln1Var2 = (ln1) obj;
            if (c == ln1Var2.a && c2 == ln1Var2.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (n46.b(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override
    public final Iterator iterator() {
        return new kn1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
