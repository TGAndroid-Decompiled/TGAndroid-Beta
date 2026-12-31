package defpackage;
public final class aya {
    public final float a;
    public final ore b;
    public final ore c;

    public aya(float f, String str, CharSequence charSequence) {
        this.b = new ore(str, 12.0f, null);
        this.c = new ore(charSequence, 12.0f, pm.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}
