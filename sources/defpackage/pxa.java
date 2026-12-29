package defpackage;
public final class pxa implements mn7 {
    public final float a;
    public final short b;

    public pxa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final et4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && pxa.class == obj.getClass()) {
                pxa pxaVar = (pxa) obj;
                if (this.a == pxaVar.a && this.b == pxaVar.b) {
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
    public final void b(a17 a17Var) {
    }
}
