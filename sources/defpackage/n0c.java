package defpackage;
public enum n0c extends p0c {
    public n0c() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char i = kk1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (kk1Var.o()) {
                        zxbVar.d(true);
                        zxbVar.c = p0c.r;
                        return;
                    }
                    zxbVar.m(this);
                    zxbVar.f('<');
                    zxbVar.c = p0c.a;
                    return;
                }
                zxbVar.a(p0c.g0);
                return;
            }
            zxbVar.a(p0c.n);
            return;
        }
        zxbVar.a(p0c.h0);
    }
}
