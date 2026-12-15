package defpackage;
public final class dx8 {
    public static final cx8 Companion = new Object();
    public final int a;
    public final String b;

    public dx8(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        f7f.a(i, 3, bx8.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dx8)) {
            return false;
        }
        dx8 dx8Var = (dx8) obj;
        if (this.a == dx8Var.a && dy5.a(this.b, dx8Var.b)) {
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

    public dx8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
