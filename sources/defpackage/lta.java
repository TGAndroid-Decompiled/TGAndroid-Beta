package defpackage;
public final class lta implements yj7 {
    public final float a;
    public final short b;

    public lta(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final er4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && lta.class == obj.getClass()) {
                lta ltaVar = (lta) obj;
                if (this.a == ltaVar.a && this.b == ltaVar.b) {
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
    public final void b(jx6 jx6Var) {
    }
}
