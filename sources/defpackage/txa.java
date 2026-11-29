package defpackage;
public final class txa {
    public final float a;
    public final qnb b;
    public final qnb c;

    public txa(float f, String str, CharSequence charSequence) {
        this.b = new qnb(str, 12.0f, null);
        this.c = new qnb(charSequence, 12.0f, hm.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}
