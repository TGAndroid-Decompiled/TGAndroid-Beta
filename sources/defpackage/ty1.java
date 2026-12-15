package defpackage;
public final class ty1 implements ov3 {
    public boolean a = false;
    public final float b;
    public final jva c;

    public ty1(float f, jva jvaVar) {
        this.b = f;
        this.c = jvaVar;
    }

    @Override
    public final void a(jza jzaVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
