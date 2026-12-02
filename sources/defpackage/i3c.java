package defpackage;
public final class i3c extends fpc {
    public boolean a = false;
    public final byte b;
    public final j3c c;

    public i3c(j3c j3cVar, int i) {
        this.c = j3cVar;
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
