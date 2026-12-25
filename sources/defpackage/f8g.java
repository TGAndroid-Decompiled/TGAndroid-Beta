package defpackage;
public final class f8g {
    public static final f8g e = new f8g(new int[0], new Object[0], false);
    public final int[] a;
    public final Object[] b;
    public int c = -1;
    public boolean d;

    public f8g(int[] iArr, Object[] objArr, boolean z) {
        this.a = iArr;
        this.b = objArr;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof f8g)) {
            return false;
        }
        f8g f8gVar = (f8g) obj;
        return true;
    }

    public final int hashCode() {
        return 506991;
    }
}
