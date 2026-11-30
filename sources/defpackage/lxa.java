package defpackage;
public final class lxa {
    public final float a;
    public final enb b;
    public final enb c;

    public lxa(float f, String str, CharSequence charSequence) {
        this.b = new enb(str, 12.0f, null);
        this.c = new enb(charSequence, 12.0f, gl.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}
