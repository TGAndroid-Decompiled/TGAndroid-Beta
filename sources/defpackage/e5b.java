package defpackage;
public final class e5b {
    public static final e5b c = new e5b(-1, -1);
    public final int a;
    public final int b;

    static {
        new e5b(0, 0);
        String str = swc.a;
    }

    public e5b(int i, int i2) {
        boolean z;
        if ((i != -1 && i < 0) || (i2 != -1 && i2 < 0)) {
            z = false;
        } else {
            z = true;
        }
        tjf.f(z);
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof e5b) {
            e5b e5bVar = (e5b) obj;
            if (this.a == e5bVar.a && this.b == e5bVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        return this.b ^ ((i << 16) | (i >>> 16));
    }

    public final String toString() {
        return this.a + "x" + this.b;
    }
}
