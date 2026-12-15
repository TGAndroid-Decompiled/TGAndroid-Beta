package defpackage;
public final class k7c extends dtc {
    public boolean a = false;
    public final byte b;
    public final l7c c;

    public k7c(l7c l7cVar, int i) {
        this.c = l7cVar;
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
