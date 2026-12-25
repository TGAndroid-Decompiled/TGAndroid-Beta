package defpackage;
public final class o49 {
    public static final n49 Companion = new Object();
    public final int a;
    public final String b;

    public o49(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        pjf.a(i, 3, m49.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o49)) {
            return false;
        }
        o49 o49Var = (o49) obj;
        if (this.a == o49Var.a && n46.a(this.b, o49Var.b)) {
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

    public o49(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
