package defpackage;
public final class vq8 {
    public static final uq8 Companion = new Object();
    public final int a;
    public final String b;

    public vq8(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        fze.a(i, 3, tq8.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vq8)) {
            return false;
        }
        vq8 vq8Var = (vq8) obj;
        if (this.a == vq8Var.a && pt5.a(this.b, vq8Var.b)) {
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

    public vq8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
