package defpackage;
public final class edf {
    public static final edf d = new edf(0, 0);
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final int b;
    public final float c;

    static {
        String str = t7f.a;
        e = "0";
        f = "1";
        g = "3";
    }

    public edf(float f2, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof edf) {
            edf edfVar = (edf) obj;
            if (this.a == edfVar.a && this.b == edfVar.b && this.c == edfVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.c) + ((((217 + this.a) * 31) + this.b) * 31);
    }

    public edf(int i, int i2) {
        this(1.0f, i, i2);
    }
}
