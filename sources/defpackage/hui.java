package defpackage;
public final class hui {
    public static final hui e = new hui(new int[0], new Object[0], false);
    public final int[] a;
    public final Object[] b;
    public int c = -1;
    public boolean d;

    public hui(int[] iArr, Object[] objArr, boolean z) {
        this.a = iArr;
        this.b = objArr;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof hui)) {
            return false;
        }
        hui huiVar = (hui) obj;
        return true;
    }

    public final int hashCode() {
        return 506991;
    }
}
