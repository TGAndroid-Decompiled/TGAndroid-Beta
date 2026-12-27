package defpackage;

import java.util.List;
public final class sb0 extends f43 {
    public final String a;
    public final int b;
    public final List c;

    public sb0(String str, int i, List list) {
        this.a = str;
        this.b = i;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f43) {
            sb0 sb0Var = (sb0) ((f43) obj);
            if (this.a.equals(sb0Var.a) && this.b == sb0Var.b && this.c.equals(sb0Var.c)) {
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
