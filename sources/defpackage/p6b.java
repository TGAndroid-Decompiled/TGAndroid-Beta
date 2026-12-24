package defpackage;
public final class p6b {
    public final float a;
    public final dxb b;
    public final dxb c;

    public p6b(float f, String str, CharSequence charSequence) {
        this.b = new dxb(str, 12.0f, null);
        this.c = new dxb(charSequence, 12.0f, bm.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}
