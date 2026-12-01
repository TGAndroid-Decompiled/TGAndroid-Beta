package defpackage;

import java.util.List;
public final class k90 extends s03 {
    public final String a;
    public final int b;
    public final List c;

    public k90(String str, int i, List list) {
        this.a = str;
        this.b = i;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s03) {
            k90 k90Var = (k90) ((s03) obj);
            if (this.a.equals(k90Var.a) && this.b == k90Var.b && this.c.equals(k90Var.c)) {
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
