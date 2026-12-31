package defpackage;
public final class lt8 {
    public static final kt8 Companion = new Object();
    public final int a;
    public final String b;

    public lt8(int i, int i2, String str) {
        if (3 == (i & 3)) {
            this.a = i2;
            this.b = str;
            return;
        }
        u6i.a(i, 3, jt8.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lt8)) {
            return false;
        }
        lt8 lt8Var = (lt8) obj;
        if (this.a == lt8Var.a && lv5.a(this.b, lt8Var.b)) {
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

    public lt8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
