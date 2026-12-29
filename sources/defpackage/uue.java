package defpackage;
public enum uue extends wue {
    public uue() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        char i = yl1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (yl1Var.o()) {
                        gseVar.d(true);
                        gseVar.c = wue.r;
                        return;
                    }
                    gseVar.m(this);
                    gseVar.f('<');
                    gseVar.c = wue.a;
                    return;
                }
                gseVar.a(wue.j0);
                return;
            }
            gseVar.a(wue.n);
            return;
        }
        gseVar.a(wue.k0);
    }
}
