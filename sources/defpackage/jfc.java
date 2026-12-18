package defpackage;
public enum jfc extends lfc {
    public jfc() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        char i = qm1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (qm1Var.o()) {
                        vccVar.d(true);
                        vccVar.c = lfc.r;
                        return;
                    }
                    vccVar.m(this);
                    vccVar.f('<');
                    vccVar.c = lfc.a;
                    return;
                }
                vccVar.a(lfc.j0);
                return;
            }
            vccVar.a(lfc.n);
            return;
        }
        vccVar.a(lfc.k0);
    }
}
