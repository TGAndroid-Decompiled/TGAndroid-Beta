package defpackage;

import java.util.Iterator;
public final class el1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new el1((char) 1, (char) 0);
    }

    public el1(char c, char c2) {
        this.a = c;
        this.b = (char) h7i.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof el1) {
            char c = this.a;
            char c2 = this.b;
            if (lv5.d(c, c2) > 0) {
                el1 el1Var = (el1) obj;
                if (lv5.d(el1Var.a, el1Var.b) > 0) {
                    return true;
                }
            }
            el1 el1Var2 = (el1) obj;
            if (c == el1Var2.a && c2 == el1Var2.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (lv5.d(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override
    public final Iterator iterator() {
        return new dl1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
