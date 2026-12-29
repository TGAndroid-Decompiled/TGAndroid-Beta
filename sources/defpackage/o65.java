package defpackage;
public final class o65 {
    public static final o65 c = new o65(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public o65(boolean z, float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
            this.b = z;
            return;
        }
        ej6.j("distance must be >= 0");
        throw null;
    }
}
