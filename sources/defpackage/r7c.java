package defpackage;
public final class r7c extends ltc {
    public boolean a = false;
    public final byte b;
    public final s7c c;

    public r7c(s7c s7cVar, int i) {
        this.c = s7cVar;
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
