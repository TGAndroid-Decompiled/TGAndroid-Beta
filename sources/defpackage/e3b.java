package defpackage;
public final class e3b {
    public final float a;
    public final ysb b;
    public final ysb c;

    public e3b(float f, String str, CharSequence charSequence) {
        this.b = new ysb(str, 12.0f, null);
        this.c = new ysb(charSequence, 12.0f, am.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}
