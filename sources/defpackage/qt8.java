package defpackage;
public final class qt8 {
    public static final pt8 Companion = new Object();
    public final int a;
    public final String b;

    public qt8(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        p2f.a(i, 3, ot8.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qt8)) {
            return false;
        }
        qt8 qt8Var = (qt8) obj;
        if (this.a == qt8Var.a && pv5.a(this.b, qt8Var.b)) {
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

    public qt8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
