package defpackage;
public final class l3d {
    public static final l3d d = new l3d(0, 0);
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final int b;
    public final float c;

    static {
        String str = ayc.a;
        e = "0";
        f = "1";
        g = "3";
    }

    public l3d(float f2, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l3d) {
            l3d l3dVar = (l3d) obj;
            if (this.a == l3dVar.a && this.b == l3dVar.b && this.c == l3dVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.c) + ((((217 + this.a) * 31) + this.b) * 31);
    }

    public l3d(int i, int i2) {
        this(1.0f, i, i2);
    }
}
