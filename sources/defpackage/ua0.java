package defpackage;

import java.util.List;
public final class ua0 extends k33 {
    public final String a;
    public final int b;
    public final List c;

    public ua0(String str, int i, List list) {
        this.a = str;
        this.b = i;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k33) {
            ua0 ua0Var = (ua0) ((k33) obj);
            if (this.a.equals(ua0Var.a) && this.b == ua0Var.b && this.c.equals(ua0Var.c)) {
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
