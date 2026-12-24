package defpackage;
public final class d7b implements ot7 {
    public final float a;
    public final short b;

    public d7b(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final ix4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && d7b.class == obj.getClass()) {
                d7b d7bVar = (d7b) obj;
                if (this.a == d7bVar.a && this.b == d7bVar.b) {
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
    public final void b(y67 y67Var) {
    }
}
