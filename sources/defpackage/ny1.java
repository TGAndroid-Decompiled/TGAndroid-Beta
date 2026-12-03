package defpackage;
public final class ny1 implements su3 {
    public boolean a = false;
    public final float b;
    public final lra c;

    public ny1(float f, lra lraVar) {
        this.b = f;
        this.c = lraVar;
    }

    @Override
    public final void a(mva mvaVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
