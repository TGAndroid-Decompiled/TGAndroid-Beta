package defpackage;
public final class oqa implements wh7 {
    public final float a;
    public final short b;

    public oqa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final np4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && oqa.class == obj.getClass()) {
                oqa oqaVar = (oqa) obj;
                if (this.a == oqaVar.a && this.b == oqaVar.b) {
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
    public final void b(jv6 jv6Var) {
    }
}
