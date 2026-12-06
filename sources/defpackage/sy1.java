package defpackage;
public final class sy1 implements yu3 {
    public boolean a = false;
    public final float b;
    public final lta c;

    public sy1(float f, lta ltaVar) {
        this.b = f;
        this.c = ltaVar;
    }

    @Override
    public final void a(jxa jxaVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
