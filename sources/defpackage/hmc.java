package defpackage;
public final class hmc {
    public static final hmc d = new hmc(0, 0);
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final int b;
    public final float c;

    static {
        String str = gic.a;
        e = "0";
        f = "1";
        g = "3";
    }

    public hmc(float f2, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hmc) {
            hmc hmcVar = (hmc) obj;
            if (this.a == hmcVar.a && this.b == hmcVar.b && this.c == hmcVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.c) + ((((217 + this.a) * 31) + this.b) * 31);
    }

    public hmc(int i, int i2) {
        this(1.0f, i, i2);
    }
}
