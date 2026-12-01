package defpackage;
public final class at8 {
    public static final zs8 Companion = new Object();
    public final int a;
    public final String b;

    public at8(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        q1f.a(i, 3, ys8.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof at8)) {
            return false;
        }
        at8 at8Var = (at8) obj;
        if (this.a == at8Var.a && vu5.a(this.b, at8Var.b)) {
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

    public at8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
