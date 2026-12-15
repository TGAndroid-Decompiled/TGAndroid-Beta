package defpackage;
public final class t4b {
    public final float a;
    public final tub b;
    public final tub c;

    public t4b(float f, String str, CharSequence charSequence) {
        this.b = new tub(str, 12.0f, null);
        this.c = new tub(charSequence, 12.0f, bm.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}
