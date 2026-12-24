package defpackage;
public final class jza implements nn7 {
    public final float a;
    public final short b;

    public jza(float f, int i) {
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
            if (obj != null && jza.class == obj.getClass()) {
                jza jzaVar = (jza) obj;
                if (this.a == jzaVar.a && this.b == jzaVar.b) {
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
    public final void b(v07 v07Var) {
    }
}
