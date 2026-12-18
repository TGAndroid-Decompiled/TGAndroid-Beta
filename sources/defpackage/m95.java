package defpackage;
public final class m95 {
    public static final m95 c = new m95(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public m95(boolean z, float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
            this.b = z;
            return;
        }
        nn6.k("distance must be >= 0");
        throw null;
    }
}
