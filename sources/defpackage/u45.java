package defpackage;
public final class u45 {
    public static final u45 c = new u45(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public u45(boolean z, float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
            this.b = z;
            return;
        }
        ei6.j("distance must be >= 0");
        throw null;
    }
}
