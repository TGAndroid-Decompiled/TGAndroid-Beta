package defpackage;

import java.util.Iterator;
public final class ol1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new ol1((char) 1, (char) 0);
    }

    public ol1(char c, char c2) {
        this.a = c;
        this.b = (char) j5f.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ol1) {
            char c = this.a;
            char c2 = this.b;
            if (dw5.b(c, c2) > 0) {
                ol1 ol1Var = (ol1) obj;
                if (dw5.b(ol1Var.a, ol1Var.b) > 0) {
                    return true;
                }
            }
            ol1 ol1Var2 = (ol1) obj;
            if (c == ol1Var2.a && c2 == ol1Var2.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (dw5.b(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override
    public final Iterator iterator() {
        return new nl1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
