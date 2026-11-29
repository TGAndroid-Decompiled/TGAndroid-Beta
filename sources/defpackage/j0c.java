package defpackage;
public final class j0c extends fmc {
    public boolean a = false;
    public final byte b;
    public final k0c c;

    public j0c(k0c k0cVar, int i) {
        this.c = k0cVar;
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
