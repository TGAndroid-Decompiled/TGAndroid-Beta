package defpackage;
public final class jxa implements jm7 {
    public final float a;
    public final short b;

    public jxa(float f, int i) {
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
            if (obj != null && jxa.class == obj.getClass()) {
                jxa jxaVar = (jxa) obj;
                if (this.a == jxaVar.a && this.b == jxaVar.b) {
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
    public final void b(rz6 rz6Var) {
    }
}
