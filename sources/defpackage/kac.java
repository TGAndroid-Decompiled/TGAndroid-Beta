package defpackage;
public final class kac extends wwc {
    public boolean a = false;
    public final byte b;
    public final lac c;

    public kac(lac lacVar, int i) {
        this.c = lacVar;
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
