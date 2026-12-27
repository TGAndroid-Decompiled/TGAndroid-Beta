package defpackage;
public enum nzd extends u0e {
    public nzd() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        char d = in1Var.d();
        fzd fzdVar = u0e.a0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                pyd pydVar = u0e.a;
                if (d != '>') {
                    if (d != 65535) {
                        eydVar.m(this);
                        in1Var.q();
                        eydVar.c = fzdVar;
                        return;
                    }
                    eydVar.l(this);
                    eydVar.c = pydVar;
                    return;
                }
                eydVar.k();
                eydVar.c = pydVar;
                return;
            }
            eydVar.c = u0e.i0;
            return;
        }
        eydVar.c = fzdVar;
    }
}
