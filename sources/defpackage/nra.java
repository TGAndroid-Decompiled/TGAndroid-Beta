package defpackage;
public final class nra {
    public static final nra c = new nra(-1, -1);
    public final int a;
    public final int b;

    static {
        new nra(0, 0);
        String str = ghc.a;
    }

    public nra(int i, int i2) {
        boolean z;
        if ((i != -1 && i < 0) || (i2 != -1 && i2 < 0)) {
            z = false;
        } else {
            z = true;
        }
        u1f.f(z);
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
        if (obj instanceof nra) {
            nra nraVar = (nra) obj;
            if (this.a == nraVar.a && this.b == nraVar.b) {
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
