package defpackage;
public final class ty1 implements rv3 {
    public boolean a = false;
    public final float b;
    public final nva c;

    public ty1(float f, nva nvaVar) {
        this.b = f;
        this.c = nvaVar;
    }

    @Override
    public final void a(nza nzaVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
