package defpackage;
public final class q25 {
    public static final q25 c = new q25(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public q25(boolean z, float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
            this.b = z;
            return;
        }
        pf6.i("distance must be >= 0");
        throw null;
    }
}
