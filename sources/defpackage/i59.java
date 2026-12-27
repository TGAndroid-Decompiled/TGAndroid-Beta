package defpackage;
public final class i59 {
    public static final h59 Companion = new Object();
    public final int a;
    public final String b;

    public i59(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        e4h.a(i, 3, g59.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i59)) {
            return false;
        }
        i59 i59Var = (i59) obj;
        if (this.a == i59Var.a && i46.a(this.b, i59Var.b)) {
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

    public i59(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
