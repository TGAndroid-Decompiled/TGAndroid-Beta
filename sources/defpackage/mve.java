package defpackage;
public final class mve extends yjf {
    public boolean a = false;
    public final byte b;
    public final nve c;

    public mve(nve nveVar, int i) {
        this.c = nveVar;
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
