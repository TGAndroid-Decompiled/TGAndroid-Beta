package defpackage;
public final class l1e extends npe {
    public boolean a = false;
    public final byte b;
    public final m1e c;

    public l1e(m1e m1eVar, int i) {
        this.c = m1eVar;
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
