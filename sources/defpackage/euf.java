package defpackage;
public final class euf {
    public static final euf e = new euf(new int[0], new Object[0], false);
    public final int[] a;
    public final Object[] b;
    public int c = -1;
    public boolean d;

    public euf(int[] iArr, Object[] objArr, boolean z) {
        this.a = iArr;
        this.b = objArr;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof euf)) {
            return false;
        }
        euf eufVar = (euf) obj;
        return true;
    }

    public final int hashCode() {
        return 506991;
    }
}
