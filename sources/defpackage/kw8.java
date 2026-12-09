package defpackage;
public final class kw8 {
    public static final jw8 Companion = new Object();
    public final int a;
    public final String b;

    public kw8(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        k5f.a(i, 3, iw8.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kw8)) {
            return false;
        }
        kw8 kw8Var = (kw8) obj;
        if (this.a == kw8Var.a && hx5.a(this.b, kw8Var.b)) {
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

    public kw8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
