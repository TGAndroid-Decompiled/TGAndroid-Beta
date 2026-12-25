package defpackage;
public final class ta5 {
    public static final ta5 c = new ta5(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public ta5(boolean z, float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
            this.b = z;
            return;
        }
        to6.k("distance must be >= 0");
        throw null;
    }
}
