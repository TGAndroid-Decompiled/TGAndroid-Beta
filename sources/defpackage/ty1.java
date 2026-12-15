package defpackage;
public final class ty1 implements qv3 {
    public boolean a = false;
    public final float b;
    public final mva c;

    public ty1(float f, mva mvaVar) {
        this.b = f;
        this.c = mvaVar;
    }

    @Override
    public final void a(mza mzaVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
