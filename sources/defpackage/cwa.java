package defpackage;
public final class cwa implements vl7 {
    public final float a;
    public final short b;

    public cwa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final ur4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && cwa.class == obj.getClass()) {
                cwa cwaVar = (cwa) obj;
                if (this.a == cwaVar.a && this.b == cwaVar.b) {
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
    public final void b(ez6 ez6Var) {
    }
}
