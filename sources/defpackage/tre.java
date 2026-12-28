package defpackage;
public enum tre extends vre {
    public tre() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char i = xl1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (xl1Var.o()) {
                        fpeVar.d(true);
                        fpeVar.c = vre.r;
                        return;
                    }
                    fpeVar.m(this);
                    fpeVar.f('<');
                    fpeVar.c = vre.a;
                    return;
                }
                fpeVar.a(vre.j0);
                return;
            }
            fpeVar.a(vre.n);
            return;
        }
        fpeVar.a(vre.k0);
    }
}
