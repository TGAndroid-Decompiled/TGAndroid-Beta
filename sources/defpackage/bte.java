package defpackage;
public enum bte extends wue {
    public bte() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        char i = yl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        gseVar.h(yl1Var.g('-', '<', 0));
                        return;
                    }
                    gseVar.l(this);
                    gseVar.c = wue.a;
                    return;
                }
                gseVar.f(i);
                gseVar.a(wue.Y);
                return;
            }
            gseVar.f(i);
            gseVar.a(wue.W);
            return;
        }
        gseVar.m(this);
        yl1Var.a();
        gseVar.f((char) 65533);
    }
}
