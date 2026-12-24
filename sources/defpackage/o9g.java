package defpackage;
public final class o9g {
    public static final o9g e = new o9g(new int[0], new Object[0], false);
    public final int[] a;
    public final Object[] b;
    public int c = -1;
    public boolean d;

    public o9g(int[] iArr, Object[] objArr, boolean z) {
        this.a = iArr;
        this.b = objArr;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof o9g)) {
            return false;
        }
        o9g o9gVar = (o9g) obj;
        return true;
    }

    public final int hashCode() {
        return 506991;
    }
}
