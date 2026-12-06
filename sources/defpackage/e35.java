package defpackage;
public final class e35 {
    public static final e35 c = new e35(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public e35(boolean z, float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
            this.b = z;
            return;
        }
        eg6.i("distance must be >= 0");
        throw null;
    }
}
