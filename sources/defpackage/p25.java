package defpackage;
public final class p25 {
    public static final p25 c = new p25(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public p25(boolean z, float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
            this.b = z;
            return;
        }
        of6.i("distance must be >= 0");
        throw null;
    }
}
