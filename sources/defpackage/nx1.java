package defpackage;
public final class nx1 implements qu3 {
    public boolean a = false;
    public final float b;
    public final apa c;

    public nx1(float f, apa apaVar) {
        this.b = f;
        this.c = apaVar;
    }

    @Override
    public final void a(ata ataVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
