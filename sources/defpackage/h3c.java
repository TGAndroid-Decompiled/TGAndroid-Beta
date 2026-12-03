package defpackage;
public final class h3c extends epc {
    public boolean a = false;
    public final byte b;
    public final i3c c;

    public h3c(i3c i3cVar, int i) {
        this.c = i3cVar;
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
