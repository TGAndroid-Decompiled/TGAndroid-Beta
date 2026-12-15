package defpackage;
public final class q4b {
    public final float a;
    public final mub b;
    public final mub c;

    public q4b(float f, String str, CharSequence charSequence) {
        this.b = new mub(str, 12.0f, null);
        this.c = new mub(charSequence, 12.0f, bm.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}
