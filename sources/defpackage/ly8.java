package defpackage;
public final class ly8 {
    public static final ky8 Companion = new Object();
    public final int a;
    public final String b;

    public ly8(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        lyh.a(i, 3, jy8.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ly8)) {
            return false;
        }
        ly8 ly8Var = (ly8) obj;
        if (this.a == ly8Var.a && vy5.a(this.b, ly8Var.b)) {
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

    public ly8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
