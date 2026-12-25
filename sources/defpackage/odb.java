package defpackage;
public final class odb {
    public final float a;
    public final t3c b;
    public final t3c c;

    public odb(float f, String str, CharSequence charSequence) {
        this.b = new t3c(str, 12.0f, null);
        this.c = new t3c(charSequence, 12.0f, cn.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}
