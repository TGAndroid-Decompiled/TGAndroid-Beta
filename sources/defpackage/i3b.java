package defpackage;
public final class i3b {
    public final float a;
    public final dtb b;
    public final dtb c;

    public i3b(float f, String str, CharSequence charSequence) {
        this.b = new dtb(str, 12.0f, null);
        this.c = new dtb(charSequence, 12.0f, bm.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}
