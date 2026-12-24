package defpackage;
public final class va5 {
    public static final va5 c = new va5(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public va5(boolean z, float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
            this.b = z;
            return;
        }
        wo6.j("distance must be >= 0");
        throw null;
    }
}
