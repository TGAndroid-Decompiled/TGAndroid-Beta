package defpackage;
public final class kta implements xj7 {
    public final float a;
    public final short b;

    public kta(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final cr4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && kta.class == obj.getClass()) {
                kta ktaVar = (kta) obj;
                if (this.a == ktaVar.a && this.b == ktaVar.b) {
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
    public final void b(hx6 hx6Var) {
    }
}
