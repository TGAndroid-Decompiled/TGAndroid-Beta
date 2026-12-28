package defpackage;
public final class uva implements hm7 {
    public final float a;
    public final short b;

    public uva(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final dt4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && uva.class == obj.getClass()) {
                uva uvaVar = (uva) obj;
                if (this.a == uvaVar.a && this.b == uvaVar.b) {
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
