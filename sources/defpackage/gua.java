package defpackage;
public final class gua {
    public static final gua c = new gua(-1, -1);
    public final int a;
    public final int b;

    static {
        new gua(0, 0);
        String str = dkc.a;
    }

    public gua(int i, int i2) {
        boolean z;
        if ((i != -1 && i < 0) || (i2 != -1 && i2 < 0)) {
            z = false;
        } else {
            z = true;
        }
        u4f.f(z);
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
        if (obj instanceof gua) {
            gua guaVar = (gua) obj;
            if (this.a == guaVar.a && this.b == guaVar.b) {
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
