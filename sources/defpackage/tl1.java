package defpackage;

import java.util.Iterator;
public final class tl1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new tl1((char) 1, (char) 0);
    }

    public tl1(char c, char c2) {
        this.a = c;
        this.b = (char) e8f.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tl1) {
            char c = this.a;
            char c2 = this.b;
            if (gy5.b(c, c2) > 0) {
                tl1 tl1Var = (tl1) obj;
                if (gy5.b(tl1Var.a, tl1Var.b) > 0) {
                    return true;
                }
            }
            tl1 tl1Var2 = (tl1) obj;
            if (c == tl1Var2.a && c2 == tl1Var2.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (gy5.b(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override
    public final Iterator iterator() {
        return new sl1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
