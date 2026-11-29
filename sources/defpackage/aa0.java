package defpackage;

import java.util.List;
public final class aa0 extends u03 {
    public final String a;
    public final int b;
    public final List c;

    public aa0(String str, int i, List list) {
        this.a = str;
        this.b = i;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u03) {
            aa0 aa0Var = (aa0) ((u03) obj);
            if (this.a.equals(aa0Var.a) && this.b == aa0Var.b && this.c.equals(aa0Var.c)) {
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
