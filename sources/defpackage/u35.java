package defpackage;
public final class u35 {
    public static final u35 c = new u35(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public u35(boolean z, float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
            this.b = z;
            return;
        }
        qf6.j("distance must be >= 0");
        throw null;
    }
}
