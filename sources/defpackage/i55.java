package defpackage;
public final class i55 {
    public static final i55 c = new i55(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public i55(boolean z, float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
            this.b = z;
            return;
        }
        vi6.i("distance must be >= 0");
        throw null;
    }
}
