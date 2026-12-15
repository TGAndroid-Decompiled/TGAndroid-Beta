package defpackage;
public final class gx8 {
    public static final fx8 Companion = new Object();
    public final int a;
    public final String b;

    public gx8(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        j7f.a(i, 3, ex8.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gx8)) {
            return false;
        }
        gx8 gx8Var = (gx8) obj;
        if (this.a == gx8Var.a && gy5.a(this.b, gx8Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public gx8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
