package defpackage;
public final class nra implements di7 {
    public final float a;
    public final short b;

    public nra(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final np4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && nra.class == obj.getClass()) {
                nra nraVar = (nra) obj;
                if (this.a == nraVar.a && this.b == nraVar.b) {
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
    public final void b(rv6 rv6Var) {
    }
}
