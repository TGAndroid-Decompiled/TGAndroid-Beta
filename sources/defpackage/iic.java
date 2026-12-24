package defpackage;
public final class iic extends h6d {
    public boolean a = false;
    public final byte b;
    public final jic c;

    public iic(jic jicVar, int i) {
        this.c = jicVar;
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
