package defpackage;
public final class ay1 implements yt3 {
    public boolean a = false;
    public final float b;
    public final wqa c;

    public ay1(float f, wqa wqaVar) {
        this.b = f;
        this.c = wqaVar;
    }

    @Override
    public final void a(uua uuaVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
