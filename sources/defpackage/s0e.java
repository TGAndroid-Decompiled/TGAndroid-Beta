package defpackage;
public enum s0e extends u0e {
    public s0e() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        char i = in1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (in1Var.o()) {
                        eydVar.d(true);
                        eydVar.c = u0e.r;
                        return;
                    }
                    eydVar.m(this);
                    eydVar.f('<');
                    eydVar.c = u0e.a;
                    return;
                }
                eydVar.a(u0e.j0);
                return;
            }
            eydVar.a(u0e.n);
            return;
        }
        eydVar.a(u0e.k0);
    }
}
