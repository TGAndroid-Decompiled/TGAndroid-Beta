package defpackage;
public final class n59 {
    public static final m59 Companion = new Object();
    public final int a;
    public final String b;

    public n59(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        wkf.a(i, 3, l59.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n59)) {
            return false;
        }
        n59 n59Var = (n59) obj;
        if (this.a == n59Var.a && q46.a(this.b, n59Var.b)) {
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

    public n59(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
