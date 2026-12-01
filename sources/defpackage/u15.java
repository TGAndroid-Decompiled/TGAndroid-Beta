package defpackage;
public final class u15 {
    public static final u15 c = new u15(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public u15(boolean z, float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
            this.b = z;
            return;
        }
        te6.i("distance must be >= 0");
        throw null;
    }
}
