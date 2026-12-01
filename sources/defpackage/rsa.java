package defpackage;
public final class rsa implements ej7 {
    public final float a;
    public final short b;

    public rsa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final kq4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && rsa.class == obj.getClass()) {
                rsa rsaVar = (rsa) obj;
                if (this.a == rsaVar.a && this.b == rsaVar.b) {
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
    public final void b(pw6 pw6Var) {
    }
}
