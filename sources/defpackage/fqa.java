package defpackage;
public final class fqa implements ah7 {
    public final float a;
    public final short b;

    public fqa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final ip4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && fqa.class == obj.getClass()) {
                fqa fqaVar = (fqa) obj;
                if (this.a == fqaVar.a && this.b == fqaVar.b) {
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
    public final void b(pu6 pu6Var) {
    }
}
