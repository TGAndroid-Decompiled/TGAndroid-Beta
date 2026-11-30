package defpackage;
public final class g1c extends cnc {
    public boolean a = false;
    public final byte b;
    public final h1c c;

    public g1c(h1c h1cVar, int i) {
        this.c = h1cVar;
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
