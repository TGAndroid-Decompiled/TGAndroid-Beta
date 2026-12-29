package defpackage;
public enum use extends wue {
    public use() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        if (yl1Var.j()) {
            gseVar.l(this);
            gseVar.c = wue.a;
            return;
        }
        char i = yl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    gseVar.h(yl1Var.g('-', '<', 0));
                    return;
                } else {
                    gseVar.a(wue.R);
                    return;
                }
            }
            gseVar.f('-');
            gseVar.a(wue.P);
            return;
        }
        gseVar.m(this);
        yl1Var.a();
        gseVar.f((char) 65533);
    }
}
