package defpackage;
public final class r5c extends krc {
    public boolean a = false;
    public final byte b;
    public final s5c c;

    public r5c(s5c s5cVar, int i) {
        this.c = s5cVar;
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
