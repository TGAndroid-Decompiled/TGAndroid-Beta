package defpackage;
public final class k2c extends doc {
    public boolean a = false;
    public final byte b;
    public final l2c c;

    public k2c(l2c l2cVar, int i) {
        this.c = l2cVar;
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
