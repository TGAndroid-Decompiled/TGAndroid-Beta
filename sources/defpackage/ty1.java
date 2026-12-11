package defpackage;
public final class ty1 implements av3 {
    public boolean a = false;
    public final float b;
    public final bua c;

    public ty1(float f, bua buaVar) {
        this.b = f;
        this.c = buaVar;
    }

    @Override
    public final void a(zxa zxaVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
