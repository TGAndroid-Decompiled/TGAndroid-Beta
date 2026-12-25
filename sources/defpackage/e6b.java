package defpackage;
public final class e6b implements at7 {
    public final float a;
    public final short b;

    public e6b(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final gx4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && e6b.class == obj.getClass()) {
                e6b e6bVar = (e6b) obj;
                if (this.a == e6bVar.a && this.b == e6bVar.b) {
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
    public final void b(j67 j67Var) {
    }
}
