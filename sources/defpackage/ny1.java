package defpackage;
public final class ny1 implements su3 {
    public boolean a = false;
    public final float b;
    public final mra c;

    public ny1(float f, mra mraVar) {
        this.b = f;
        this.c = mraVar;
    }

    @Override
    public final void a(nva nvaVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
