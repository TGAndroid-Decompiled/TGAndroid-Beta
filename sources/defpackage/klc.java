package defpackage;
public final class klc {
    public static final klc d = new klc(0, 0);
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final int b;
    public final float c;

    static {
        String str = jhc.a;
        e = "0";
        f = "1";
        g = "3";
    }

    public klc(float f2, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof klc) {
            klc klcVar = (klc) obj;
            if (this.a == klcVar.a && this.b == klcVar.b && this.c == klcVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.c) + ((((217 + this.a) * 31) + this.b) * 31);
    }

    public klc(int i, int i2) {
        this(1.0f, i, i2);
    }
}
