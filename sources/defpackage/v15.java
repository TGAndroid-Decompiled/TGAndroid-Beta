package defpackage;
public final class v15 {
    public static final v15 c = new v15(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public v15(boolean z, float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
            this.b = z;
            return;
        }
        ue6.j("distance must be >= 0");
        throw null;
    }
}
