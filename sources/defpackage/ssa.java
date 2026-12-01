package defpackage;
public final class ssa implements ej7 {
    public final float a;
    public final short b;

    public ssa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final jq4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ssa.class == obj.getClass()) {
                ssa ssaVar = (ssa) obj;
                if (this.a == ssaVar.a && this.b == ssaVar.b) {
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
    public final void b(ow6 ow6Var) {
    }
}
