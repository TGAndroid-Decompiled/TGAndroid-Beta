package defpackage;
public final class pa5 {
    public static final pa5 c = new pa5(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public pa5(boolean z, float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
            this.b = z;
            return;
        }
        po6.j("distance must be >= 0");
        throw null;
    }
}
