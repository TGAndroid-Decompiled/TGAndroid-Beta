package defpackage;
public final class p02 implements mz3 {
    public boolean a = false;
    public final float b;
    public final g5b c;

    public p02(float f, g5b g5bVar) {
        this.b = f;
        this.c = g5bVar;
    }

    @Override
    public final void a(g9b g9bVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
