package defpackage;
public final class pt8 {
    public static final ot8 Companion = new Object();
    public final int a;
    public final String b;

    public pt8(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        o2f.a(i, 3, nt8.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pt8)) {
            return false;
        }
        pt8 pt8Var = (pt8) obj;
        if (this.a == pt8Var.a && ov5.a(this.b, pt8Var.b)) {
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

    public pt8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
