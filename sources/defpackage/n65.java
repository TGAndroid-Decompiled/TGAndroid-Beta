package defpackage;
public final class n65 {
    public static final n65 c = new n65(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public n65(boolean z, float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
            this.b = z;
            return;
        }
        ji6.l("distance must be >= 0");
        throw null;
    }
}
