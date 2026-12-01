package defpackage;
public final class ay1 implements yt3 {
    public boolean a = false;
    public final float b;
    public final sqa c;

    public ay1(float f, sqa sqaVar) {
        this.b = f;
        this.c = sqaVar;
    }

    @Override
    public final void a(qua quaVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
