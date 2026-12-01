package defpackage;
public final class p2c extends koc {
    public boolean a = false;
    public final byte b;
    public final q2c c;

    public p2c(q2c q2cVar, int i) {
        this.c = q2cVar;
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
