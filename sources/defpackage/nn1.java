package defpackage;

import java.util.Iterator;
public final class nn1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new nn1((char) 1, (char) 0);
    }

    public nn1(char c, char c2) {
        this.a = c;
        this.b = (char) klf.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nn1) {
            char c = this.a;
            char c2 = this.b;
            if (q46.b(c, c2) > 0) {
                nn1 nn1Var = (nn1) obj;
                if (q46.b(nn1Var.a, nn1Var.b) > 0) {
                    return true;
                }
            }
            nn1 nn1Var2 = (nn1) obj;
            if (c == nn1Var2.a && c2 == nn1Var2.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (q46.b(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override
    public final Iterator iterator() {
        return new mn1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
