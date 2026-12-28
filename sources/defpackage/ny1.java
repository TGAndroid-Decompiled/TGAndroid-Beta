package defpackage;
public final class ny1 implements fw3 {
    public boolean a = false;
    public final float b;
    public final xta c;

    public ny1(float f, xta xtaVar) {
        this.b = f;
        this.c = xtaVar;
    }

    @Override
    public final void a(xxa xxaVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
