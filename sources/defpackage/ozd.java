package defpackage;
public enum ozd extends u0e {
    public ozd() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        char d = in1Var.d();
        pyd pydVar = u0e.a;
        if (d != '>') {
            if (d != 65535) {
                eydVar.m(this);
                in1Var.q();
                eydVar.c = u0e.a0;
                return;
            }
            eydVar.l(this);
            eydVar.c = pydVar;
            return;
        }
        eydVar.i.l = true;
        eydVar.k();
        eydVar.c = pydVar;
    }
}
