package defpackage;
public final class t7c extends ntc {
    public boolean a = false;
    public final byte b;
    public final u7c c;

    public t7c(u7c u7cVar, int i) {
        this.c = u7cVar;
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
