package defpackage;
public final class j45 {
    public static final j45 c = new j45(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public j45(boolean z, float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
            this.b = z;
            return;
        }
        ih6.i("distance must be >= 0");
        throw null;
    }
}
