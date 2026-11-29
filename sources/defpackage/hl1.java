package defpackage;

import java.util.Iterator;
public final class hl1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new hl1((char) 1, (char) 0);
    }

    public hl1(char c, char c2) {
        this.a = c;
        this.b = (char) sze.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hl1) {
            char c = this.a;
            char c2 = this.b;
            if (pt5.b(c, c2) > 0) {
                hl1 hl1Var = (hl1) obj;
                if (pt5.b(hl1Var.a, hl1Var.b) > 0) {
                    return true;
                }
            }
            hl1 hl1Var2 = (hl1) obj;
            if (c == hl1Var2.a && c2 == hl1Var2.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (pt5.b(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override
    public final Iterator iterator() {
        return new gl1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
