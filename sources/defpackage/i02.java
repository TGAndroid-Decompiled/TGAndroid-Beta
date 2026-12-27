package defpackage;
public final class i02 implements gz3 {
    public boolean a = false;
    public final float b;
    public final y4b c;

    public i02(float f, y4b y4bVar) {
        this.b = f;
        this.c = y4bVar;
    }

    @Override
    public final void a(z8b z8bVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
