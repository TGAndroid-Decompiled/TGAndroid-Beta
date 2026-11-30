package defpackage;
public final class ox1 implements et3 {
    public boolean a = false;
    public final float b;
    public final ppa c;

    public ox1(float f, ppa ppaVar) {
        this.b = f;
        this.c = ppaVar;
    }

    @Override
    public final void a(pta ptaVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
