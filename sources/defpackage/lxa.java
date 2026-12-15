package defpackage;
public final class lxa implements lm7 {
    public final float a;
    public final short b;

    public lxa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final is4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && lxa.class == obj.getClass()) {
                lxa lxaVar = (lxa) obj;
                if (this.a == lxaVar.a && this.b == lxaVar.b) {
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
    public final void b(tz6 tz6Var) {
    }
}
