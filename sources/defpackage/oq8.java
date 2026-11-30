package defpackage;
public final class oq8 {
    public static final nq8 Companion = new Object();
    public final int a;
    public final String b;

    public oq8(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        tye.a(i, 3, mq8.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oq8)) {
            return false;
        }
        oq8 oq8Var = (oq8) obj;
        if (this.a == oq8Var.a && us5.a(this.b, oq8Var.b)) {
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

    public oq8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
