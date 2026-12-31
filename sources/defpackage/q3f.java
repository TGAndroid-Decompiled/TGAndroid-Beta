package defpackage;
public enum q3f extends s3f {
    public q3f() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char i = fl1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (fl1Var.o()) {
                        c1fVar.d(true);
                        c1fVar.c = s3f.r;
                        return;
                    }
                    c1fVar.m(this);
                    c1fVar.f('<');
                    c1fVar.c = s3f.a;
                    return;
                }
                c1fVar.a(s3f.j0);
                return;
            }
            c1fVar.a(s3f.n);
            return;
        }
        c1fVar.a(s3f.k0);
    }
}
