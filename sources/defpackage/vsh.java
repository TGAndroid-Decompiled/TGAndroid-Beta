package defpackage;
public final class vsh {
    public static final vsh e = new vsh(new int[0], new Object[0], false);
    public final int[] a;
    public final Object[] b;
    public int c = -1;
    public boolean d;

    public vsh(int[] iArr, Object[] objArr, boolean z) {
        this.a = iArr;
        this.b = objArr;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof vsh)) {
            return false;
        }
        vsh vshVar = (vsh) obj;
        return true;
    }

    public final int hashCode() {
        return 506991;
    }
}
