package defpackage;
public final class rz1 implements ey3 {
    public boolean a = false;
    public final float b;
    public final k3b c;

    public rz1(float f, k3b k3bVar) {
        this.b = f;
        this.c = k3bVar;
    }

    @Override
    public final void a(j7b j7bVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
