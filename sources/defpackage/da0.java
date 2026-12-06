package defpackage;

import java.util.List;
public final class da0 extends q13 {
    public final String a;
    public final int b;
    public final List c;

    public da0(String str, int i, List list) {
        this.a = str;
        this.b = i;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q13) {
            da0 da0Var = (da0) ((q13) obj);
            if (this.a.equals(da0Var.a) && this.b == da0Var.b && this.c.equals(da0Var.c)) {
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
