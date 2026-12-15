package defpackage;
public final class ixa implements im7 {
    public final float a;
    public final short b;

    public ixa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final hs4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ixa.class == obj.getClass()) {
                ixa ixaVar = (ixa) obj;
                if (this.a == ixaVar.a && this.b == ixaVar.b) {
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
    public final void b(qz6 qz6Var) {
    }
}
