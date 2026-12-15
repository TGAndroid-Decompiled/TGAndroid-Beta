package defpackage;
public final class ex8 {
    public static final dx8 Companion = new Object();
    public final int a;
    public final String b;

    public ex8(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        h7f.a(i, 3, cx8.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ex8)) {
            return false;
        }
        ex8 ex8Var = (ex8) obj;
        if (this.a == ex8Var.a && ey5.a(this.b, ex8Var.b)) {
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

    public ex8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
