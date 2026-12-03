package defpackage;
public final class o25 {
    public static final o25 c = new o25(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public o25(boolean z, float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
            this.b = z;
            return;
        }
        nf6.i("distance must be >= 0");
        throw null;
    }
}
