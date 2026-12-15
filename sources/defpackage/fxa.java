package defpackage;
public final class fxa implements fm7 {
    public final float a;
    public final short b;

    public fxa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final fs4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && fxa.class == obj.getClass()) {
                fxa fxaVar = (fxa) obj;
                if (this.a == fxaVar.a && this.b == fxaVar.b) {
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
    public final void b(nz6 nz6Var) {
    }
}
