package defpackage;

import java.util.Iterator;
public final class pm1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new pm1((char) 1, (char) 0);
    }

    public pm1(char c, char c2) {
        this.a = c;
        this.b = (char) xif.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pm1) {
            char c = this.a;
            char c2 = this.b;
            if (j36.b(c, c2) > 0) {
                pm1 pm1Var = (pm1) obj;
                if (j36.b(pm1Var.a, pm1Var.b) > 0) {
                    return true;
                }
            }
            pm1 pm1Var2 = (pm1) obj;
            if (c == pm1Var2.a && c2 == pm1Var2.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (j36.b(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override
    public final Iterator iterator() {
        return new om1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
