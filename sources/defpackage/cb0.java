package defpackage;

import java.util.List;
public final class cb0 extends k13 {
    public final String a;
    public final int b;
    public final List c;

    public cb0(String str, int i, List list) {
        this.a = str;
        this.b = i;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k13) {
            cb0 cb0Var = (cb0) ((k13) obj);
            if (this.a.equals(cb0Var.a) && this.b == cb0Var.b && this.c.equals(cb0Var.c)) {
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
