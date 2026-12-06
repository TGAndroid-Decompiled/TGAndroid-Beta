package defpackage;
public final class d5c extends brc {
    public boolean a = false;
    public final byte b;
    public final e5c c;

    public d5c(e5c e5cVar, int i) {
        this.c = e5cVar;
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
