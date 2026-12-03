package defpackage;

import java.util.Iterator;
public final class il1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new il1((char) 1, (char) 0);
    }

    public il1(char c, char c2) {
        this.a = c;
        this.b = (char) b3f.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof il1) {
            char c = this.a;
            char c2 = this.b;
            if (ov5.b(c, c2) > 0) {
                il1 il1Var = (il1) obj;
                if (ov5.b(il1Var.a, il1Var.b) > 0) {
                    return true;
                }
            }
            il1 il1Var2 = (il1) obj;
            if (c == il1Var2.a && c2 == il1Var2.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (ov5.b(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override
    public final Iterator iterator() {
        return new hl1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
