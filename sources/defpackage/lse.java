package defpackage;
public final class lse extends bgf {
    public boolean a = false;
    public final byte b;
    public final mse c;

    public lse(mse mseVar, int i) {
        this.c = mseVar;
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
