package defpackage;
public final class c7g {
    public static final c7g e = new c7g(new int[0], new Object[0], false);
    public final int[] a;
    public final Object[] b;
    public int c = -1;
    public boolean d;

    public c7g(int[] iArr, Object[] objArr, boolean z) {
        this.a = iArr;
        this.b = objArr;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c7g)) {
            return false;
        }
        c7g c7gVar = (c7g) obj;
        return true;
    }

    public final int hashCode() {
        return 506991;
    }
}
