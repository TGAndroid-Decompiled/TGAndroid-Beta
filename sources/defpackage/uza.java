package defpackage;
public final class uza {
    public final float a;
    public final ppb b;
    public final ppb c;

    public uza(float f, String str, CharSequence charSequence) {
        this.b = new ppb(str, 12.0f, null);
        this.c = new ppb(charSequence, 12.0f, gl.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}
