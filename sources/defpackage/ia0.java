package defpackage;

import java.util.List;
public final class ia0 extends t13 {
    public final String a;
    public final int b;
    public final List c;

    public ia0(String str, int i, List list) {
        this.a = str;
        this.b = i;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t13) {
            ia0 ia0Var = (ia0) ((t13) obj);
            if (this.a.equals(ia0Var.a) && this.b == ia0Var.b && this.c.equals(ia0Var.c)) {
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
