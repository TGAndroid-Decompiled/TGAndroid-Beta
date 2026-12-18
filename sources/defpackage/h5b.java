package defpackage;
public final class h5b implements cs7 {
    public final float a;
    public final short b;

    public h5b(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final ew4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && h5b.class == obj.getClass()) {
                h5b h5bVar = (h5b) obj;
                if (this.a == h5bVar.a && this.b == h5bVar.b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override
    public final void b(m57 m57Var) {
    }
}
