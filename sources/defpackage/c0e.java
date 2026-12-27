package defpackage;
public enum c0e extends u0e {
    public c0e() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        char d = in1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    pyd pydVar = u0e.a;
                    if (d != '>') {
                        if (d != 65535) {
                            eydVar.m(this);
                            eydVar.c = u0e.G0;
                            return;
                        }
                        eydVar.l(this);
                        eydVar.j();
                        eydVar.c = pydVar;
                        return;
                    }
                    eydVar.m(this);
                    eydVar.j();
                    eydVar.c = pydVar;
                    return;
                }
                eydVar.m(this);
                eydVar.c = u0e.y0;
                return;
            }
            eydVar.m(this);
            eydVar.c = u0e.x0;
            return;
        }
        eydVar.c = u0e.w0;
    }
}
