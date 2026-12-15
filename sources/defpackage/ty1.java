package defpackage;
public final class ty1 implements rv3 {
    public boolean a = false;
    public final float b;
    public final pva c;

    public ty1(float f, pva pvaVar) {
        this.b = f;
        this.c = pvaVar;
    }

    @Override
    public final void a(pza pzaVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
