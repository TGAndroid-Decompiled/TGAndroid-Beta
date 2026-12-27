package defpackage;

import java.util.Iterator;
public final class hn1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new hn1((char) 1, (char) 0);
    }

    public hn1(char c, char c2) {
        this.a = c;
        this.b = (char) r4h.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hn1) {
            char c = this.a;
            char c2 = this.b;
            if (i46.d(c, c2) > 0) {
                hn1 hn1Var = (hn1) obj;
                if (i46.d(hn1Var.a, hn1Var.b) > 0) {
                    return true;
                }
            }
            hn1 hn1Var2 = (hn1) obj;
            if (c == hn1Var2.a && c2 == hn1Var2.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (i46.d(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override
    public final Iterator iterator() {
        return new gn1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
