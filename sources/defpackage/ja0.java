package defpackage;

import java.util.List;
public final class ja0 extends d23 {
    public final String a;
    public final int b;
    public final List c;

    public ja0(String str, int i, List list) {
        this.a = str;
        this.b = i;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d23) {
            ja0 ja0Var = (ja0) ((d23) obj);
            if (this.a.equals(ja0Var.a) && this.b == ja0Var.b && this.c.equals(ja0Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "Thread{name=" + this.a + ", importance=" + this.b + ", frames=" + this.c + "}";
    }
}
