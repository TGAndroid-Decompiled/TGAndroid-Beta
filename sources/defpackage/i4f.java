package defpackage;
public final class i4f extends csf {
    public boolean a = false;
    public final byte b;
    public final j4f c;

    public i4f(j4f j4fVar, int i) {
        this.c = j4fVar;
        this.b = i;
    }

    @Override
    public final void a() {
        this.a = true;
    }

    @Override
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override
    public final void c() {
        if (!this.a) {
            this.c.a.setVisibility(this.b);
        }
    }
}
