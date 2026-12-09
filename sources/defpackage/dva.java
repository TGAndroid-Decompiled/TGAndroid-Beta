package defpackage;
public final class dva {
    public static final dva c = new dva(-1, -1);
    public final int a;
    public final int b;

    static {
        new dva(0, 0);
        String str = wkc.a;
    }

    public dva(int i, int i2) {
        boolean z;
        if ((i != -1 && i < 0) || (i2 != -1 && i2 < 0)) {
            z = false;
        } else {
            z = true;
        }
        p5f.f(z);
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
        if (obj instanceof dva) {
            dva dvaVar = (dva) obj;
            if (this.a == dvaVar.a && this.b == dvaVar.b) {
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
