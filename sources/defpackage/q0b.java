package defpackage;
public final class q0b {
    public final float a;
    public final mqb b;
    public final mqb c;

    public q0b(float f, String str, CharSequence charSequence) {
        this.b = new mqb(str, 12.0f, null);
        this.c = new mqb(charSequence, 12.0f, ol.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}
