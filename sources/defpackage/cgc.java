package defpackage;
public final class cgc extends x3d {
    public boolean a = false;
    public final byte b;
    public final dgc c;

    public cgc(dgc dgcVar, int i) {
        this.c = dgcVar;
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
