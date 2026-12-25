package defpackage;
public final class a2d {
    public static final a2d d = new a2d(0, 0);
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final int b;
    public final float c;

    static {
        String str = swc.a;
        e = "0";
        f = "1";
        g = "3";
    }

    public a2d(float f2, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a2d) {
            a2d a2dVar = (a2d) obj;
            if (this.a == a2dVar.a && this.b == a2dVar.b && this.c == a2dVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.c) + ((((217 + this.a) * 31) + this.b) * 31);
    }

    public a2d(int i, int i2) {
        this(1.0f, i, i2);
    }
}
