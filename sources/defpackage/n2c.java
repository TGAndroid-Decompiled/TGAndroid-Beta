package defpackage;
public final class n2c extends goc {
    public boolean a = false;
    public final byte b;
    public final o2c c;

    public n2c(o2c o2cVar, int i) {
        this.c = o2cVar;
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
