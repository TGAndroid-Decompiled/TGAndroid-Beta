package defpackage;
public final class d05 {
    public static final d05 b = new d05(Float.POSITIVE_INFINITY);
    public final float a;

    public d05(float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
        } else {
            kr5.i("epsY must be >= 0");
            throw null;
        }
    }
}
