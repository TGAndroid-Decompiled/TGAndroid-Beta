package defpackage;
public final class neb {
    public final float a;
    public final z4c b;
    public final z4c c;

    public neb(float f, String str, CharSequence charSequence) {
        this.b = new z4c(str, 12.0f, null);
        this.c = new z4c(charSequence, 12.0f, cn.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}
