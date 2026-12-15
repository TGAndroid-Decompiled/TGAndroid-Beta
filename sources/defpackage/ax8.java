package defpackage;
public final class ax8 {
    public static final zw8 Companion = new Object();
    public final int a;
    public final String b;

    public ax8(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        v6f.a(i, 3, yw8.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ax8)) {
            return false;
        }
        ax8 ax8Var = (ax8) obj;
        if (this.a == ax8Var.a && by5.a(this.b, ax8Var.b)) {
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

    public ax8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
