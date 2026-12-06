package defpackage;
public final class gva implements pk7 {
    public final float a;
    public final short b;

    public gva(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final or4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && gva.class == obj.getClass()) {
                gva gvaVar = (gva) obj;
                if (this.a == gvaVar.a && this.b == gvaVar.b) {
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
    public final void b(zx6 zx6Var) {
    }
}
