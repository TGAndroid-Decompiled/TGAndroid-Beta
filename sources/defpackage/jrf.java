package defpackage;
public final class jrf {
    public static final jrf e = new jrf(new int[0], new Object[0], false);
    public final int[] a;
    public final Object[] b;
    public int c = -1;
    public boolean d;

    public jrf(int[] iArr, Object[] objArr, boolean z) {
        this.a = iArr;
        this.b = objArr;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof jrf)) {
            return false;
        }
        jrf jrfVar = (jrf) obj;
        return true;
    }

    public final int hashCode() {
        return 506991;
    }
}
