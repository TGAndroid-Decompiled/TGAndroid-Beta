package defpackage;
public final class ny1 implements uu3 {
    public boolean a = false;
    public final float b;
    public final ysa c;

    public ny1(float f, ysa ysaVar) {
        this.b = f;
        this.c = ysaVar;
    }

    @Override
    public final void a(axa axaVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
