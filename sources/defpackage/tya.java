package defpackage;
public final class tya {
    public final float a;
    public final mob b;
    public final mob c;

    public tya(float f, String str, CharSequence charSequence) {
        this.b = new mob(str, 12.0f, null);
        this.c = new mob(charSequence, 12.0f, hl.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}
