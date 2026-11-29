package defpackage;
public final class my1 implements zt3 {
    public boolean a = false;
    public final float b;
    public final qoa c;

    public my1(float f, qoa qoaVar) {
        this.b = f;
        this.c = qoaVar;
    }

    @Override
    public final void a(qsa qsaVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
