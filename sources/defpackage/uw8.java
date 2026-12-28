package defpackage;
public final class uw8 {
    public static final tw8 Companion = new Object();
    public final int a;
    public final String b;

    public uw8(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        xuh.a(i, 3, sw8.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uw8)) {
            return false;
        }
        uw8 uw8Var = (uw8) obj;
        if (this.a == uw8Var.a && uy5.a(this.b, uw8Var.b)) {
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

    public uw8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
