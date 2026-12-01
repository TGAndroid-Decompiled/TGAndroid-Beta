package defpackage;
public final class bt8 {
    public static final at8 Companion = new Object();
    public final int a;
    public final String b;

    public bt8(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        r1f.a(i, 3, zs8.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bt8)) {
            return false;
        }
        bt8 bt8Var = (bt8) obj;
        if (this.a == bt8Var.a && uu5.a(this.b, bt8Var.b)) {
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

    public bt8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
