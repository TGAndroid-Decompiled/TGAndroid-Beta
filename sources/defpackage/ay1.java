package defpackage;
public final class ay1 implements zt3 {
    public boolean a = false;
    public final float b;
    public final vqa c;

    public ay1(float f, vqa vqaVar) {
        this.b = f;
        this.c = vqaVar;
    }

    @Override
    public final void a(tua tuaVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
