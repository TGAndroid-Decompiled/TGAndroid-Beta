package defpackage;
public final class v7c extends ptc {
    public boolean a = false;
    public final byte b;
    public final w7c c;

    public v7c(w7c w7cVar, int i) {
        this.c = w7cVar;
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
