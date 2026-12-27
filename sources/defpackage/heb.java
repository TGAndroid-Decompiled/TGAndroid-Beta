package defpackage;
public final class heb {
    public final float a;
    public final eod b;
    public final eod c;

    public heb(float f, String str, CharSequence charSequence) {
        this.b = new eod(str, 12.0f, null);
        this.c = new eod(charSequence, 12.0f, an.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}
