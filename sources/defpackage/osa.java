package defpackage;
public final class osa implements dj7 {
    public final float a;
    public final short b;

    public osa(float f, int i) {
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
            if (obj != null && osa.class == obj.getClass()) {
                osa osaVar = (osa) obj;
                if (this.a == osaVar.a && this.b == osaVar.b) {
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
