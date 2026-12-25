package defpackage;
public final class n02 implements kz3 {
    public boolean a = false;
    public final float b;
    public final g4b c;

    public n02(float f, g4b g4bVar) {
        this.b = f;
        this.c = g4bVar;
    }

    @Override
    public final void a(h8b h8bVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
