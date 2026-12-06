package defpackage;
public final class n2b {
    public final float a;
    public final hsb b;
    public final hsb c;

    public n2b(float f, String str, CharSequence charSequence) {
        this.b = new hsb(str, 12.0f, null);
        this.c = new hsb(charSequence, 12.0f, ul.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}
